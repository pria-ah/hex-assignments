
import java.util.Scanner;

public class task1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units consumed: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units < 0) {
            System.out.println("Invalid units");
        }
        else if (units <= 100) {
            bill = units * 1.50;
        }
        else if (units <= 200) {
            bill = (100 * 1.50) + ((units - 100) * 2.50);
        }
        else if (units <= 400) {
            bill = (100 * 1.50) +
                   (100 * 2.50) +
                   ((units - 200) * 4.00);
        }
        else {
            bill = (100 * 1.50) +
                   (100 * 2.50) +
                   (200 * 4.00) +
                   ((units - 400) * 6.00);
        }

        if (units >= 0) {
            System.out.println("Total Electricity Bill: Rs." + bill);
        }

        sc.close();
    }
}
