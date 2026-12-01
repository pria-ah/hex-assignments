
import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter consumer category (Domestic/Commercial/Industrial): ");
        String category = sc.nextLine();

        double fixedCharge = switch (category.toUpperCase()) {
            case "DOMESTIC" -> 50;
            case "COMMERCIAL" -> 150;
            case "INDUSTRIAL" -> 300;
            default -> -1;
        };

        if (fixedCharge == -1) {
            System.out.println("Invalid consumer category");
        }
        else {
            System.out.println("Consumer Category: " + category);
            System.out.println("Fixed Charge: Rs." + fixedCharge);
        }

        sc.close();
    }
}
