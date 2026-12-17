class Product {
    int productId;
    String name;
    double price;
    static double taxPercentage = 18.0;
    static {
        System.out.println("Inventory Management System Loaded");
    }
    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }
    void displayDetails() {
        double finalPrice = price + (price * taxPercentage / 100);
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + finalPrice);
    }
    static void changeTax(double newTax) {
        taxPercentage = newTax;
    }
    static void calculateFinalPrice(double price) {
        double finalPrice = price + (price * taxPercentage / 100);
        System.out.println("Final Price: " + finalPrice);
    }
}
public class static10 {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 2000);
        System.out.println("Before changing tax percentage:");
        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
        Product.changeTax(12.0);
        System.out.println("After changing tax percentage:");
        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
        Product.calculateFinalPrice(10000);
    }
}
