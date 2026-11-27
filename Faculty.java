public class Faculty extends Member {
    public static final int MAX_ITEMS = 5;
    public static final int LOAN_PERIOD_DAYS = 30;

    public Faculty(String id, String name) {
        super(id, name, MAX_ITEMS, LOAN_PERIOD_DAYS);
    }

    @Override
    public MemberType getMemberType() {
        return MemberType.FACULTY;
    }
}
