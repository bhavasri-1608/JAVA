abstract class Shape{
    abstract void calculateArea();
    void display(){
        System.out.println("calculating area");
    }
}
class circle extends Shape{
    double radius;
    circle(long radius){
        this.radius=radius;
    }
    @Override
    void calculateArea(){
        System.out.println("circle area:"+(3.14*radius*radius));
    }
}
class rectangle extends Shape{
    double length;
    double breadth;
    rectangle(double length,double breadth){
        this.length=length;
        this.breadth=breadth;
    }
    @Override
    void calculateArea(){
        System.out.println("rectangle area:"+(length*breadth));
    }
}
public class abstractEx3{
    public static void main(String[] args) {
        circle c=new circle(5);
        rectangle r= new rectangle(10, 5);
        c.display();
        c.calculateArea();
        r.display();
        r.calculateArea();
    }
}