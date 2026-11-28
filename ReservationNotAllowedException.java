public class ReservationNotAllowedException extends LibraryException {
    public ReservationNotAllowedException(String message) {
        super(message);
    }

    public static ReservationNotAllowedException itemAvailable(String id) {
        return new ReservationNotAllowedException(id + " is available");
    }

    public static ReservationNotAllowedException alreadyHolds(String memberId, String id) {
        return new ReservationNotAllowedException(memberId + " already has " + id);
    }

    public static ReservationNotAllowedException alreadyReserved(String memberId, String id) {
        return new ReservationNotAllowedException(memberId + " already reserved " + id);
    }
}
