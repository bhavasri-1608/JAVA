class Consumer {
    int consumerNumber;
    double units;
    static double pricePerUnit = 5.50;
    Consumer(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }
    void calculateBill() {
        double bill = units * pricePerUnit;
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs." + bill);
    }
    static void changeRate(double newRate) {
        pricePerUnit = newRate;
    }
    static void calculateBillForUnits(double units) {
        System.out.println("Bill Amount: Rs." + (units * pricePerUnit));
    }
}
public class stati6 {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 150);
        Consumer c3 = new Consumer(103, 200);
        System.out.println("Before changing the rate:");
        c1.calculateBill();
        c2.calculateBill();
        c3.calculateBill();
        Consumer.changeRate(7.00);
        System.out.println("After changing the rate:");
        c1.calculateBill();
        c2.calculateBill();
        c3.calculateBill();
        Consumer.calculateBillForUnits(250);
    }
}
