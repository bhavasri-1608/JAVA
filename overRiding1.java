class Employee {
    String name;
    int id;
    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    protected void calculateSalary() {
        System.out.println("Employee Salary");
    }
}
class Manager extends Employee {
    double basicSalary;
    Manager(String name, int id, double basicSalary) {
        super(name, id);
        this.basicSalary = basicSalary;
    }
public void calculateSalary() {
        System.out.println("Manager Salary: " + (basicSalary + basicSalary * 0.30));
    }
}
class Developer extends Employee {
    double basicSalary;
    Developer(String name, int id, double basicSalary) {
        super(name, id);
        this.basicSalary = basicSalary;
    }
    public void calculateSalary() {
        System.out.println("Developer Salary: " + (basicSalary + basicSalary * 0.20));
    }
}
class Intern extends Employee {
    Intern(String name, int id) {
        super(name, id);
    }
    public void calculateSalary() {
        System.out.println("Intern Salary: 12000");
    }
}
public class overRiding1 {
    public static void main(String[] args) {
        Employee e;
        e = new Manager("Arun", 101, 50000);
        e.calculateSalary();
        e = new Developer("Bala", 102, 40000);
        e.calculateSalary();
        e = new Intern("Kumar", 103);
        e.calculateSalary();
    }
}
