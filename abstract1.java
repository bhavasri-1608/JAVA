abstract class Employee {
    final int emp_id;
    String name;
    Employee(int emp_id, String name) {
        this.emp_id = emp_id;
        this.name = name;
    }
    abstract void calculateSalary();
    void display() {
        System.out.println("Employee id:"+emp_id);
        System.out.println("Employee name:"+name);
    }
}
class TeachingStaff extends Employee{
    double salary;
    TeachingStaff(int emp_id,String name,double salary){
        super(emp_id,name);
        this.salary = salary;
    }
    @Override
    void calculateSalary(){
    System.out.println("Teaching staff salary:"+salary);
    }

}
class AdministrativeStaff extends Employee{
    double salary;
    AdministrativeStaff(int emp_id, String name, double salary) {
        super(emp_id, name);
        this.salary = salary;
    }
    @Override
    void calculateSalary() {
        System.out.println("Administratve staff salary:" + salary);
    }
}
public class abstract1{
    public static void main(String[] args) {
       Employee e1=new AdministrativeStaff(101,"bhavi",100000);
       Employee e2=new TeachingStaff(102,"catherine",75000);
       e1.display();
       e1.calculateSalary();
       e2.display();
       e2.calculateSalary();    }
}
