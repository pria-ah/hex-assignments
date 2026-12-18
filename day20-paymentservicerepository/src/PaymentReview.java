public class PaymentReview {
    public double calculate(int id, double a) {
        double result = a + 10;
        return result;
    }

    public void process(double amount) {
        if (amount > 0) {
            System.out.println("Payment successful");
        }
    }
}
