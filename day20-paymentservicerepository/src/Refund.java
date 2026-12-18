
public class Refund {
    private int refundId;
    private double refundAmount;

    public Refund(int refundId, double refundAmount) {
        this.refundId = refundId;
        this.refundAmount = refundAmount;
    }
    public int getRefundId() {
    return refundId;
}

    public boolean validateRefund(Payment payment) {
        if (refundAmount <= 0) {
            throw new IllegalArgumentException("Invalid refund amount");

        }

        if (refundAmount > payment.getAmount()) {
            throw new IllegalArgumentException("Refund cannot exceed payment amount");
        }

        return true;
    }
}
