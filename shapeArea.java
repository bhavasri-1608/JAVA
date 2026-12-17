import java.util.ArrayList;
abstract class Shape {
    String name;
    Shape(String name) {
        this.name = name;
    }
    abstract double area();
   void display() {
        System.out.println(name + " Area: " + area());
    }
}
class Circle extends Shape {
    double radius;
    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }
    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}
class Rectangle extends Shape {
    double length;
    double breadth;
    Rectangle(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    double area() {
        return length * breadth;
    }
}
class Triangle extends Shape {
    double base;
    double height;
    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }
    @Override
    double area() {
        return 0.5 * base * height;
    }
}
public class shapeArea {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5));
        shapes.add(new Rectangle(10, 4));
        shapes.add(new Triangle(8, 6));
        Shape largest = shapes.get(0);
        System.out.println("--- SHAPE AREAS ---");
        for (Shape s : shapes) {
            s.display();
            if (s.area() > largest.area()) {
                largest = s;
            }
        }
        System.out.println("\nLargest Shape: " + largest.name);
        System.out.println("Largest Area: " + largest.area());
    }
}
