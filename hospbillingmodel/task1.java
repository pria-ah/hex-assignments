
enum VisitType {
    OUTPATIENT,
    INPATIENT,
    EMERGENCY
}



abstract class Visit {

    private final int visitId;
    private Patient patient;
    private Doctor doctor;
    private VisitType visitType;

    Visit(int visitId, Patient patient, Doctor doctor,
          VisitType visitType) {

        this.visitId = visitId;
        this.patient = patient;
        this.doctor = doctor;
        this.visitType = visitType;
    }

    public int getVisitId() {
        return visitId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    abstract double calculateBill();

    // Method overloading
    double calculateBill(double discount) {
        return calculateBill() -
               (calculateBill() * discount / 100);
    }
}


public class task1 {

    public static void main(String[] args) {

        System.out.println("Visit Types:");

        for (VisitType type : VisitType.values()) {
            System.out.println(type);
        }

        System.out.println("\nAbstract class Visit created.");
        System.out.println("Abstract method calculateBill() declared.");
    }
}
