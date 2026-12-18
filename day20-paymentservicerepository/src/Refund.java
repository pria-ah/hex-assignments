
public class Refund {
    private int refundId;
    private double refundAmount;

    public Refund(int refundId, double refundAmount) {
        this.refundId = refundId;
        this.refundAmount = refundAmount;
    }

    public boolean validateRefund(Payment payment) {
        if (refundAmount <= 0) {
            throw new IllegalArgumentException("Refund amount must be greater than zero");
        }

        if (refundAmount > payment.getAmount()) {
            throw new IllegalArgumentException("Refund cannot exceed payment amount");
        }

        return true;
    }
}
