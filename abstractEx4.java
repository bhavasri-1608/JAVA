abstract class Payment {
    abstract void makePayment();
    void paymentInfo(){
        System.out.println("Processing Payment");
    }
}
class UPI extends Payment{
    @Override
    void makePayment(){
    System.out.println("Payment through UPI");
}
}
class creditCard extends Payment{

    @Override
    void makePayment(){
    System.out.println("Payment through Credit Card");
}

}
public class abstractEx4{
    public static void main(String[] args) {
        Payment p1=new UPI();
        Payment p2=new creditCard();
        p1.paymentInfo();
        p1.makePayment();
        p2.paymentInfo();
        p2.makePayment();
    }
}
