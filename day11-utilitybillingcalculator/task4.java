
import java.util.Scanner;

public class task4 {

    static double calculateBill(int units) {

        double bill = 0;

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

        return bill;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 12-month electricity statement
        int units;
        double bill;

        System.out.println("12-MONTH ELECTRICITY STATEMENT");

        for (int i = 1; i <= 12; i++) {

            System.out.print("Enter units for month " + i + ": ");
            units = sc.nextInt();

            if (units < 0) {
                System.out.println("Invalid units. Enter again.");
                i--;
                continue;
            }

            bill = calculateBill(units);

            System.out.println("Month " + i +
                               " Bill: Rs." + bill);
        }

        // Read meter readings until user enters 0
        int reading;

        System.out.println("\nMETER READING SECTION");

        do {
            System.out.print("Enter meter reading (0 to stop): ");
            reading = sc.nextInt();

            if (reading > 0) {
                System.out.println("Meter reading: " + reading);
            }
            else if (reading < 0) {
                System.out.println("Invalid reading");
            }

        } while (reading != 0);

        System.out.println("Meter reading process completed.");

        sc.close();
    }
}
