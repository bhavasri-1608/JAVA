abstract class Employee{
    int employeeId;
    String name;
    int absentDays;
    final String policyCode="POL101";
    Employee(int employeeId,String name,int absentDays){
        this.employeeId=employeeId;
        this.name=name;
        this.absentDays=absentDays;
    }
    abstract void calculateSalaryDeduction();
    void attendanceReport(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Absent Days: "+absentDays);
        System.out.println("Policy Code: "+policyCode);
    }
}
class PermanentEmployee extends Employee{
    PermanentEmployee(int employeeId,String name,int absentDays){
        super(employeeId,name,absentDays);
    }
    @Override
    void calculateSalaryDeduction(){
        System.out.println("Salary Deduction: "+(absentDays*500));
    }
}
class ContractEmployee extends Employee{
    ContractEmployee(int employeeId,String name,int absentDays){
        super(employeeId,name,absentDays);
    }
    @Override
    void calculateSalaryDeduction(){
        System.out.println("Salary Deduction: "+(absentDays*300));
    }
}
public class abstract8{
    public static void main(String[] args){
        Employee e1=new PermanentEmployee(101,"Arun",2);
        Employee e2=new ContractEmployee(102,"Priya",3);
        e1.attendanceReport();
        e1.calculateSalaryDeduction();
        System.out.println();
        e2.attendanceReport();
        e2.calculateSalaryDeduction();
    }
}
