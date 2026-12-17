
class VisitDemo {

    Patient patient;
    Doctor doctor;

    VisitDemo(Patient patient, Doctor doctor) {
        this.patient = patient;
        this.doctor = doctor;
    }

    void display() {
        System.out.println("Patient: " +
                           patient.getPatientName());

        System.out.println("Doctor: " +
                           doctor.getDoctorName());

        System.out.println("Visit has both Patient and Doctor.");
    }
}

public class task5 {

    public static void main(String[] args) {

        Patient p = new Patient(104, "Arun");
        Doctor d = new Doctor(4, "Dr. Kumar");

        VisitDemo v = new VisitDemo(p, d);

        v.display();
    }
}
