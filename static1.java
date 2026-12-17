class Student {
    int studentId;
    String name;
    static int totalStudents = 0;
    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;
    }
    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
    }
    static void displayTotalStudents() {
        System.out.println("Total Registered Students: " + totalStudents);
    }
}
public class static1 {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Bhavi");
        Student s2 = new Student(102, "Anu");
        Student s3 = new Student(103, "Priya");
        Student s4 = new Student(104, "Kavi");
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
        s4.displayDetails();
        Student.displayTotalStudents();
    }
}
