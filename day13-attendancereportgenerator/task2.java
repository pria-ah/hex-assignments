
public class task2 {
    public static void main(String[] args) {

        String[] learnerIds = {"L101", "L102", "L103", "L104"};
        String[] learnerNames = {
            "  Asha  ", "Ravi", "  Priya ", "Kumar"
        };

        int[] attended = {18, 15, 20, 12};
        int totalClasses = 20;

        System.out.println("ATTENDANCE REPORT");
        System.out.println("=".repeat(65));

        String heading = String.join("",
                String.format("%-12s", "Learner ID"),
                String.format("%-20s", "Learner Name"),
                String.format("%-12s", "Attended"),
                String.format("%-12s", "Total"),
                "Percentage");

        System.out.println(heading);
        System.out.println("-".repeat(65));

        for (int i = 0; i < learnerIds.length; i++) {

            String id = learnerIds[i].substring(1);
            String name = learnerNames[i].strip();

            double percentage =
                    (attended[i] * 100.0) / totalClasses;

            String row = String.format(
                    "%-12s%-20s%-12d%-12d%.2f%%",
                    "L" + id,
                    name,
                    attended[i],
                    totalClasses,
                    percentage
            );

            System.out.println(row);
        }

        System.out.println("=".repeat(65));
    }
}
