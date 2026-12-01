
public class task4 {

    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Arun");
        Patient p2 = new Patient(102, "Priya");
        Patient p3 = new Patient(103, "Kavin");

        Doctor d1 = new Doctor(1, "Dr. Kumar");
        Doctor d2 = new Doctor(2, "Dr. Meena");
        Doctor d3 = new Doctor(3, "Dr. Ravi");

        // Array of Visit objects
        Visit[] visits = {
            new OutPatientVisit(201, p1, d1, 500),
            new InPatientVisit(202, p2, d2, 2000, 3),
            new EmergencyVisit(203, p3, d3, 1000, 500)
        };

        // Polymorphic loop
        System.out.println("HOSPITAL BILL SUMMARY");

        for (Visit v : visits) {

            System.out.println("\nVisit ID: " + v.getVisitId());
            System.out.println("Visit Type: " + v.getVisitType());
            System.out.println("Patient: " +
                               v.getPatient().getPatientName());
            System.out.println("Doctor: " +
                               v.getDoctor().getDoctorName());
            System.out.println("Bill Amount: Rs." +
                               v.calculateBill());
        }

        // 2D array for department-wise monthly totals
        double[][] monthlyTotals = {
            {5000, 6000, 7000},
            {4000, 4500, 5000},
            {3000, 3500, 4000}
        };

        String[] departments = {
            "Cardiology",
            "Neurology",
            "Emergency"
        };

        System.out.println("\nDEPARTMENT MONTHLY TOTALS");

        for (int i = 0; i < monthlyTotals.length; i++) {

            double total = 0;

            for (int j = 0; j < monthlyTotals[i].length; j++) {
                total += monthlyTotals[i][j];
            }

            System.out.println(departments[i] +
                               ": Rs." + total);
        }
    }
}
