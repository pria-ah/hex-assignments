
class OutPatientVisit extends Visit {

    private double consultationFee;

    OutPatientVisit(int id, Patient p, Doctor d, double fee) {
        super(id, p, d, VisitType.OUTPATIENT);
        consultationFee = fee;
    }

    @Override
    double calculateBill() {
        return consultationFee;
    }
}

class InPatientVisit extends Visit {

    private double perDayCharge;
    private int days;

    InPatientVisit(int id, Patient p, Doctor d,
                   double charge, int days) {
        super(id, p, d, VisitType.INPATIENT);
        perDayCharge = charge;
        this.days = days;
    }

    @Override
    double calculateBill() {
        return perDayCharge * days;
    }
}

class EmergencyVisit extends Visit {

    private double baseCharge;
    private double surcharge;

    EmergencyVisit(int id, Patient p, Doctor d,
                   double base, double surcharge) {
        super(id, p, d, VisitType.EMERGENCY);
        baseCharge = base;
        this.surcharge = surcharge;
    }

    @Override
    double calculateBill() {
        return baseCharge + surcharge;
    }
}
