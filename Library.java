import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Library {
    private final Map<String, LibraryItem> items = new TreeMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final Map<String, Loan> activeLoans = new HashMap<>();
    private final Map<String, Deque<Member>> reservations = new HashMap<>();
    private int today = 0;

    public int getToday() {
        return today;
    }

    public void advance(int days) {
        this.today += days;
    }

    public void addItem(LibraryItem item) {
        items.put(item.getId(), item);
    }

    public void addBook(String id, String title, String author) {
        addItem(new Book(id, title, author));
    }

    public void addMagazine(String id, String title, String issue) {
        addItem(new Magazine(id, title, issue));
    }

    public void addReferenceBook(String id, String title, String author) {
        addItem(new ReferenceBook(id, title, author));
    }

    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    public void addMember(String id, String name, String type) {
        addMember(MemberFactory.create(id, name, type));
    }

    public List<LibraryItem> search(String text) {
        List<LibraryItem> results = new ArrayList<>();
        for (LibraryItem item : items.values()) {
            if (item.matchesTitle(text)) {
                results.add(item);
            }
        }
        results.sort(java.util.Comparator.comparing(LibraryItem::getTitle, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(LibraryItem::getId));
        return results;
    }

    public List<Loan> getLoansOf(String memberId) throws LibraryException {
        Member member = findMember(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }
        List<Loan> memberLoans = new ArrayList<>(member.getLoans());
        memberLoans.sort(java.util.Comparator.comparingInt(Loan::getDueDay)
                .thenComparing(l -> l.getItem().getId()));
        return memberLoans;
    }

    public List<Loan> getOverdueLoans() {
        List<Loan> overdue = new ArrayList<>();
        for (Loan loan : activeLoans.values()) {
            if (loan.isOverdue(today)) {
                overdue.add(loan);
            }
        }
        overdue.sort(java.util.Comparator.comparingInt((Loan l) -> l.daysLate(today)).reversed()
                .thenComparing(l -> l.getItem().getId()));
        return overdue;
    }

    public Collection<LibraryItem> getAllItems() {
        return items.values();
    }

    public Loan getLoanForItem(String itemId) {
        return activeLoans.get(itemId);
    }

    public int borrow(String memberId, String itemId) throws LibraryException {
        Member member = findMember(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }

        LibraryItem item = findItem(itemId);
        if (item == null) {
            throw new ItemNotFoundException(itemId);
        }

        if (!item.isBorrowable()) {
            throw ItemNotAvailableException.notBorrowable(itemId);
        }

        if (activeLoans.containsKey(itemId)) {
            throw ItemNotAvailableException.onLoan(itemId);
        }

        if (member.hasReachedLimit()) {
            throw new BorrowLimitExceededException(memberId, member.getMaxItems());
        }

        int dueDay = today + member.getLoanPeriodDays();
        int fineRate = ((Borrowable) item).getFinePerDay();
        Loan loan = new Loan(item, member, today, dueDay, fineRate);
        activeLoans.put(itemId, loan);
        member.addLoan(loan);

        Deque<Member> queue = reservations.get(itemId);
        if (queue != null) {
            queue.removeIf(m -> m.getId().equals(memberId));
        }

        return dueDay;
    }

    public ReturnResult returnItem(String itemId) throws LibraryException {
        LibraryItem item = findItem(itemId);
        if (item == null) {
            throw new ItemNotFoundException(itemId);
        }

        Loan loan = activeLoans.remove(itemId);
        if (loan == null) {
            throw new ItemNotOnLoanException(itemId);
        }

        loan.getMember().removeLoan(loan);
        int fine = loan.calculateFine(today);

        // Check if there are reservations for this item
        Deque<Member> queue = reservations.get(itemId);
        if (queue != null && !queue.isEmpty()) {
            Iterator<Member> it = queue.iterator();
            while (it.hasNext()) {
                Member nextMember = it.next();
                if (!nextMember.hasReachedLimit()) {
                    it.remove();
                    int dueDay = today + nextMember.getLoanPeriodDays();
                    int fineRate = ((Borrowable) item).getFinePerDay();
                    Loan newLoan = new Loan(item, nextMember, today, dueDay, fineRate);
                    activeLoans.put(itemId, newLoan);
                    nextMember.addLoan(newLoan);
                    return new ReturnResult(fine, nextMember.getId(), dueDay);
                }
                // Members at their limit are skipped and stay in the queue
            }
        }

        return new ReturnResult(fine);
    }

    public void reserve(String memberId, String itemId) throws LibraryException {
        Member member = findMember(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }

        LibraryItem item = findItem(itemId);
        if (item == null) {
            throw new ItemNotFoundException(itemId);
        }

        if (!item.isBorrowable()) {
            throw ItemNotAvailableException.notBorrowable(itemId);
        }

        Loan currentLoan = activeLoans.get(itemId);
        if (currentLoan == null) {
            throw ReservationNotAllowedException.itemAvailable(itemId);
        }

        if (member.holdsItem(itemId)) {
            throw ReservationNotAllowedException.alreadyHolds(memberId, itemId);
        }

        Deque<Member> queue = reservations.computeIfAbsent(itemId, k -> new ArrayDeque<>());
        for (Member m : queue) {
            if (m.getId().equals(memberId)) {
                throw ReservationNotAllowedException.alreadyReserved(memberId, itemId);
            }
        }

        queue.addLast(member);
    }

    public LibraryItem findItem(String id) {
        return items.get(id);
    }

    public Member findMember(String id) {
        return members.get(id);
    }
}
