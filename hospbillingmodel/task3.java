
class Patient {

    private int patientId;
    private String patientName;

    Patient(int id, String name) {
        patientId = id;
        patientName = name;
    }

    public String getPatientName() {
        return patientName;
    }
}

class Doctor {

    private int doctorId;
    private String doctorName;

    Doctor(int id, String name) {
        doctorId = id;
        doctorName = name;
    }

    public String getDoctorName() {
        return doctorName;
    }
}

public class task3 {

    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Arun");
        Patient p2 = new Patient(102, "Priya");
        Patient p3 = new Patient(103, "Kavin");

        Doctor d1 = new Doctor(1, "Dr. Kumar");
        Doctor d2 = new Doctor(2, "Dr. Meena");
        Doctor d3 = new Doctor(3, "Dr. Ravi");

        Visit v1 = new OutPatientVisit(201, p1, d1, 500);

        Visit v2 = new InPatientVisit(202, p2, d2, 2000, 3);

        Visit v3 = new EmergencyVisit(203, p3, d3, 1000, 500);

        Visit[] visits = {v1, v2, v3};

        System.out.println("HOSPITAL VISIT DETAILS");

        for (Visit v : visits) {

            System.out.println("\nVisit ID: " + v.getVisitId());

            System.out.println("Visit Type: " + v.getVisitType());

            System.out.println("Patient: " +
                               v.getPatient().getPatientName());

            System.out.println("Doctor: " +
                               v.getDoctor().getDoctorName());

            System.out.println("Original Bill: Rs." +
                               v.calculateBill());

            System.out.println("Bill after 10% discount: Rs." +
                               v.calculateBill(10));
        }
    }
}
