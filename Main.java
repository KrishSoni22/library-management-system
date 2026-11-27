public class Main {
    public static void main(String[] args) {
        // Step 7: Hand tests verifying limits and fine rates before commands exist
        LibraryItem book = new Book("B1", "Introduction to Algorithms", "Cormen");
        LibraryItem mag = new Magazine("M1", "Resonance", "Oct 2026");
        LibraryItem ref = new ReferenceBook("R1", "Mahabharata", "Vyasa");

        Member student = new Student("S1", "Ananya Rao");
        Member staff = new Staff("T1", "Ravi Kumar");
        Member faculty = new Faculty("F1", "Meera Iyer");

        System.out.println("--- Item Tests ---");
        System.out.println("Book: " + book.getTitle() + ", Borrowable: " + book.isBorrowable() + ", Fine: " + ((Borrowable) book).getFinePerDay());
        System.out.println("Magazine: " + mag.getTitle() + ", Borrowable: " + mag.isBorrowable() + ", Fine: " + ((Borrowable) mag).getFinePerDay());
        System.out.println("ReferenceBook: " + ref.getTitle() + ", Borrowable: " + ref.isBorrowable());

        System.out.println("--- Member Tests ---");
        System.out.println("Student: " + student.getName() + ", Max: " + student.getMaxItems() + ", Period: " + student.getLoanPeriodDays());
        System.out.println("Staff: " + staff.getName() + ", Max: " + staff.getMaxItems() + ", Period: " + staff.getLoanPeriodDays());
        System.out.println("Faculty: " + faculty.getName() + ", Max: " + faculty.getMaxItems() + ", Period: " + faculty.getLoanPeriodDays());
    }
}
