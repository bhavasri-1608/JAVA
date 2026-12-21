abstract class Employee{
    String name;
Employee(String name){
 this.name=name;
}
abstract void calculateSalary();
    void displayName(){
       System.out.println("Employee Name:"+name);
    }
}
class Developer extends Employee{
    double salary;
    Developer(String name,double salary){
        super(name);
        this.salary=salary;
    }
    @Override
    void calculateSalary(){
        System.out.println("Employee Name:"+name);
        System.out.println("salary:"+salary);
        }
}
public class abstractEx2{
    public static void main(String[] args) {
        Developer  d=new Developer("bhavii",50000);
        d.calculateSalary();
    }
}