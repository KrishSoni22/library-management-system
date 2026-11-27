import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Member {
    protected final String id;
    protected final String name;
    protected final int maxItems;
    protected final int loanPeriodDays;
    protected final List<Loan> loans = new ArrayList<>();

    public Member(String id, String name, int maxItems, int loanPeriodDays) {
        this.id = id;
        this.name = name;
        this.maxItems = maxItems;
        this.loanPeriodDays = loanPeriodDays;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMaxItems() {
        return maxItems;
    }

    public int getLoanPeriodDays() {
        return loanPeriodDays;
    }

    public abstract MemberType getMemberType();

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public boolean hasReachedLimit() {
        return loans.size() >= maxItems;
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    public boolean holdsItem(String itemId) {
        for (Loan loan : loans) {
            if (loan.getItem().getId().equals(itemId)) {
                return true;
            }
        }
        return false;
    }
}
