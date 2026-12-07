
import java.time.LocalDate;

public class task3 {

    public static void main(String[] args) {

        String[] records = {
            "L101|Asha|2024-03-01|P",
            "L102|Ravi|2024-03-02|A",
            "L103|Priya|2024-03-03|P",
            "L104|Kumar|invalid-date|P",
            "L105|2024-03-04|P",
            "L106|Meena|2024-03-05|X"
        };

        System.out.println("Valid Attendance Records:");

        for (String record : records) {

            String[] parts = record.split("\\|", -1);

            if (parts.length == 4 &&
                parts[0].matches("L\\d+") &&
                !parts[1].isBlank() &&
                (parts[3].equals("P") || parts[3].equals("A"))) {

                try {
                    LocalDate.parse(parts[2]);

                    System.out.println(
                        "ID: " + parts[0] +
                        ", Name: " + parts[1] +
                        ", Date: " + parts[2] +
                        ", Status: " + parts[3]
                    );

                } catch (Exception e) {
                    System.out.println("Malformed: " + record);
                }

            } else {
                System.out.println("Malformed: " + record);
            }
        }
    }
}
