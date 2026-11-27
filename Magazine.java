public class Magazine extends LibraryItem implements Borrowable {
    private final String issue;
    public static final int FINE_PER_DAY = 1;

    public Magazine(String id, String title, String issue) {
        super(id, title);
        this.issue = issue;
    }

    public String getIssue() {
        return issue;
    }

    @Override
    public ItemType getType() {
        return ItemType.MAGAZINE;
    }

    @Override
    public int getFinePerDay() {
        return FINE_PER_DAY;
    }
}
