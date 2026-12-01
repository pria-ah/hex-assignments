
public class task5 {

    public static void main(String[] args) {

        // 1. Integer Division
        int a = 10;
        int b = 3;

        System.out.println("INTEGER DIVISION");
        System.out.println("Incorrect Result: " + (a / b));

        double correctDivision = (double) a / b;

        System.out.println("Correct Result: " + correctDivision);


        // 2. Integer Overflow
        int x = 2147483647;
        int y = x + 1;

        System.out.println("\nINTEGER OVERFLOW");
        System.out.println("Incorrect Result: " + y);

        long correctValue = (long) x + 1;

        System.out.println("Correct Result: " + correctValue);


        // 3. Double to Integer Conversion
        double amount = 250.75;

        int convertedAmount = (int) amount;

        System.out.println("\nDOUBLE TO INTEGER");
        System.out.println("Original Amount: " + amount);
        System.out.println("Converted Amount: " + convertedAmount);

        int roundedAmount = (int) Math.round(amount);

        System.out.println("Correct Rounded Amount: " + roundedAmount);
    }
}
