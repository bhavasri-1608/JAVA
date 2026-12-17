import java.util.ArrayList;
class Staff {
    int id;
    String name;
    double salary;
Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    double calculatePay() {
        return salary;
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Pay: Rs." + calculatePay());
    }
}
class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;
    Doctor(int id, String name, double salary,
           String specialization, double consultationFee,
           int patientsSeen) {
        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }
    @Override
    double calculatePay() {
        return salary + (consultationFee * patientsSeen);
    }
   @Override
    void display() {
        System.out.println("\n--- Doctor ---");
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Patients Seen: " + patientsSeen);
    }
}
class Nurse extends Staff {
    String shift;
    int wardNumber;
    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }
    @Override
    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 1000;
        }
        return salary;
    }
    @Override
    void display() {
        System.out.println("\n--- Nurse ---");
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
    }
}
class Technician extends Staff {
    String labName;
    int certifications;
    Technician(int id, String name, double salary,
               String labName, int certifications) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }
    @Override
    double calculatePay() {
        return salary + (certifications * 500);
    }
   @Override
    void display() {
        System.out.println("\n--- Technician ---");
        super.display();
        System.out.println("Lab: " + labName);
        System.out.println("Certifications: " + certifications);
    }
}
public class hospitalStaff {
    public static void main(String[] args) {
        ArrayList<Staff> staffList = new ArrayList<>();
        staffList.add(new Doctor(
            101, "Arun", 50000, "Cardiology", 500, 20
        ));
        staffList.add(new Nurse(
            102, "Priya", 25000, "Night", 5
        ));
        staffList.add(new Technician(
            103, "Kavin", 30000, "Blood Lab", 3
        ));
        double totalPayroll = 0;
        System.out.println("=== HOSPITAL PAYROLL REPORT ===");
        for (Staff s : staffList) {
            s.display();
            totalPayroll += s.calculatePay();
        }
        System.out.println("\nTotal Hospital Payroll: Rs."
                           + totalPayroll);
    }
}

