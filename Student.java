public class Student extends Member {
    public static final int MAX_ITEMS = 3;
    public static final int LOAN_PERIOD_DAYS = 14;

    public Student(String id, String name) {
        super(id, name, MAX_ITEMS, LOAN_PERIOD_DAYS);
    }

    @Override
    public MemberType getMemberType() {
        return MemberType.STUDENT;
    }
}
