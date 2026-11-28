public class ReturnResult {
    private final int fine;
    private final String reissuedMemberId;
    private final int reissuedDueDay;

    public ReturnResult(int fine) {
        this(fine, null, -1);
    }

    public ReturnResult(int fine, String reissuedMemberId, int reissuedDueDay) {
        this.fine = fine;
        this.reissuedMemberId = reissuedMemberId;
        this.reissuedDueDay = reissuedDueDay;
    }

    public int getFine() {
        return fine;
    }

    public boolean isReissued() {
        return reissuedMemberId != null;
    }

    public String getReissuedMemberId() {
        return reissuedMemberId;
    }

    public int getReissuedDueDay() {
        return reissuedDueDay;
    }
}
