public class Staff extends Member {
    public static final int MAX_ITEMS = 4;
    public static final int LOAN_PERIOD_DAYS = 21;

    public Staff(String id, String name) {
        super(id, name, MAX_ITEMS, LOAN_PERIOD_DAYS);
    }

    @Override
    public MemberType getMemberType() {
        return MemberType.STAFF;
    }
}
