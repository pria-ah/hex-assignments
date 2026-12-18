
public class Payment {
    private int paymentId;
    private double amount;
    private String status;

    public Payment(int paymentId, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }

        this.paymentId = paymentId;
        this.amount = amount;
        this.status = "PROCESSING";
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public boolean validatePayment() {
        return paymentId > 0 && amount > 0;
    }

    public void processPayment() {
        status = "SUCCESS";
    }
}
