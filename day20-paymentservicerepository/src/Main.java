
public class Main {
    public static void main(String[] args) {
        Payment payment = new Payment(101, 1500);

        if (payment.validatePayment()) {
            System.out.println("Payment processed successfully");
            payment.processPayment();
        }

        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Amount: " + payment.getAmount());
        System.out.println("Status: " + payment.getStatus());

        Refund refund = new Refund(201, 500);

        if (refund.validateRefund(payment)) {
            System.out.println("Refund validated successfully");
        }
    }
}
