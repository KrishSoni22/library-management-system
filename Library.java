import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Library {
    private final Map<String, LibraryItem> items = new TreeMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final Map<String, Loan> activeLoans = new HashMap<>();
    private int today = 0;

    public int getToday() {
        return today;
    }

    public void advance(int days) {
        this.today += days;
    }

    public void addBook(String id, String title, String author) {
        items.put(id, new Book(id, title, author));
    }

    public void addMagazine(String id, String title, String issue) {
        items.put(id, new Magazine(id, title, issue));
    }

    public void addReferenceBook(String id, String title, String author) {
        items.put(id, new ReferenceBook(id, title, author));
    }

    public void addMember(String id, String name, String type) {
        Member member = MemberFactory.create(id, name, type);
        members.put(id, member);
    }

    public Collection<LibraryItem> getAllItems() {
        return items.values();
    }

    public Loan getLoanForItem(String itemId) {
        return activeLoans.get(itemId);
    }

    public int borrow(String memberId, String itemId) throws Exception {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        int dueDay = today + member.getLoanPeriodDays();
        int fineRate = ((Borrowable) item).getFinePerDay();
        Loan loan = new Loan(item, member, today, dueDay, fineRate);
        activeLoans.put(itemId, loan);
        member.addLoan(loan);
        return dueDay;
    }

    public int returnItem(String itemId) throws Exception {
        Loan loan = activeLoans.remove(itemId);
        loan.getMember().removeLoan(loan);
        return loan.calculateFine(today);
    }

    public LibraryItem findItem(String id) {
        return items.get(id);
    }

    public Member findMember(String id) {
        return members.get(id);
    }
}
