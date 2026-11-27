public class MemberFactory {
    public static Member create(String id, String name, String type) {
        if (type == null) {
            throw new IllegalArgumentException("Member type cannot be null");
        }
        switch (type.trim().toUpperCase()) {
            case "STUDENT":
                return new Student(id, name);
            case "STAFF":
                return new Staff(id, name);
            case "FACULTY":
                return new Faculty(id, name);
            default:
                throw new IllegalArgumentException("Unknown member type: " + type);
        }
    }
}
