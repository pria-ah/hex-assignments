
record AttendanceRecord(
    String learnerId,
    String learnerName,
    String date,
    String status
) {
}

public class task4 {
    public static void main(String[] args) {

        AttendanceRecord record = new AttendanceRecord(
            "L101", "Asha", "2024-03-01", "P"
        );

        System.out.println("Attendance Record");
        System.out.println("Learner ID: " + record.learnerId());
        System.out.println("Learner Name: " + record.learnerName());
        System.out.println("Date: " + record.date());
        System.out.println("Status: " + record.status());

        System.out.println("\nComplete Record:");
        System.out.println(record);
    }
}
