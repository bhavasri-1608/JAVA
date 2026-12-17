class Customer {
    int customerId;
    String name;
    int cartProducts;
    static int totalProducts = 0;
    Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.cartProducts = 0;
    }
    void addProduct(int count) {
        cartProducts += count;
        totalProducts += count;
    }
    void displayCart() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Products in Cart: " + cartProducts);
    }
    static void displayTotalProducts() {
        System.out.println("Total Products in All Carts: " + totalProducts);
    }
}
public class static5 {
    public static void main(String[] args) {
        Customer c1 = new Customer(101, "Bhavi");
        Customer c2 = new Customer(102, "Anu");
        Customer c3 = new Customer(103, "Priya");
        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);
        c1.displayCart();
        c2.displayCart();
        c3.displayCart();
        Customer.displayTotalProducts();
    }
}