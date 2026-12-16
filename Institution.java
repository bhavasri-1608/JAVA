class Institution {
    String name;
    String location;
    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution built");
    }
    void display() {
        System.out.println("Institution: " + name);
        System.out.println("Location: " + location);
    }
    void cleanup() {
        System.out.println("Institution cleaned");
    }
}
class College extends Institution {
    String university;
    int departments;
    College(String name, String location,
            String university, int departments) {
        super(name, location);
        this.university = university;
        this.departments = departments;
        System.out.println("College built");
    }
    @Override
    void display() {
        super.display();
        System.out.println("University: " + university);
        System.out.println("Departments: " + departments);
    }
    @Override
    void cleanup() {
        System.out.println("College cleaned");
        super.cleanup();
    }
}
class Department extends College {
    String departmentName;
    String hod;
    Department(String name, String location,
               String university, int departments,
               String departmentName, String hod) {
        super(name, location, university, departments);
        this.departmentName = departmentName;
        this.hod = hod;
        System.out.println("Department built");
    }
    @Override
    void display() {
        super.display();
        System.out.println("Department: " + departmentName);
        System.out.println("HOD: " + hod);
    }
    @Override
    void cleanup() {
        System.out.println("Department cleaned");
        super.cleanup();
    }
}
public class institution{
    public static void main(String[] args) {
        Department d = new Department(
            "Hindusthan Institution",
            "Coimbatore",
            "Anna University",
            10,
            "Computer Science",
            "Dr. Kumar"
        );
        System.out.println("\n--- DETAILS ---");
        d.display();
        System.out.println("\n--- CLEANUP ---");
        d.cleanup();
    }
}
