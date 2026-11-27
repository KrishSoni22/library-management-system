public abstract class LibraryItem {
    protected final String id;
    protected final String title;

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public abstract ItemType getType();

    public boolean isBorrowable() {
        return this instanceof Borrowable;
    }

    public boolean matchesTitle(String text) {
        if (text == null || title == null) {
            return false;
        }
        return title.toLowerCase().contains(text.toLowerCase());
    }
}
