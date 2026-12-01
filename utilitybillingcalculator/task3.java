
import java.util.Scanner;

public class task3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();

        System.out.print("Enter consumer category (Domestic/Commercial/Industrial): ");
        String category = sc.next();

        System.out.print("Is payment late? (true/false): ");
        boolean latePayment = sc.nextBoolean();

        System.out.print("Is payment online? (true/false): ");
        boolean onlinePayment = sc.nextBoolean();

        double bill = 0;

        if (units < 0) {
            System.out.println("Invalid units");
            sc.close();
            return;
        }

        if (units <= 100) {
            bill = units * 1.50;
        }
        else if (units <= 200) {
            bill = 100 * 1.50 + (units - 100) * 2.50;
        }
        else if (units <= 400) {
            bill = 100 * 1.50 + 100 * 2.50
                   + (units - 200) * 4.00;
        }
        else {
            bill = 100 * 1.50 + 100 * 2.50
                   + 200 * 4.00 + (units - 400) * 6.00;
        }

        double fixedCharge = switch (category.toUpperCase()) {
            case "DOMESTIC" -> 50;
            case "COMMERCIAL" -> 150;
            case "INDUSTRIAL" -> 300;
            default -> -1;
        };

        if (fixedCharge == -1) {
            System.out.println("Invalid consumer category");
            sc.close();
            return;
        }

        bill = bill + fixedCharge;

        double surcharge = 0;
        double rebate = 0;

        if (latePayment) {
            surcharge = bill * 5 / 100;
        }

        if (onlinePayment) {
            rebate = bill * 2 / 100;
        }

        // Operator precedence: multiplication and division
        // are evaluated before addition and subtraction.
        double finalBill = bill + surcharge - rebate;

        System.out.println("\nELECTRICITY BILL");
        System.out.println("Base Bill: Rs." + bill);
        System.out.println("Late Surcharge: Rs." + surcharge);
        System.out.println("Online Rebate: Rs." + rebate);
        System.out.println("Final Bill: Rs." + finalBill);

        sc.close();
    }
}
