abstract class Patient {
    final int patientId;
    String name;
    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }
    abstract void calculateTreatmentCharge();
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }
}
class Inpatient extends Patient {
    double charge;
    Inpatient(int patientId, String name, double charge) {
        super(patientId, name);
        this.charge = charge;
    }
    @Override
    void calculateTreatmentCharge() {
        System.out.println("Inpatient Treatment Charge: " + charge);
    }
}
class Outpatient extends Patient {
    double charge;
    Outpatient(int patientId, String name, double charge) {
        super(patientId, name);
        this.charge = charge;
    }
    @Override
    void calculateTreatmentCharge() {
        System.out.println("Outpatient Treatment Charge: " + charge);
    }
}
public class abstract5{
    public static void main(String[] args) {
        Patient p1 = new Inpatient(101, "Arun", 15000);
        Patient p2 = new Outpatient(102, "Priya", 2000);
        p1.displayDetails();
        p1.calculateTreatmentCharge();
        p2.displayDetails();
        p2.calculateTreatmentCharge();
    }
}
