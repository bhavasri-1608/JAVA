abstract class Payment{
    final int transaction_id;
    double amount;
    Payment(int transaction_id,double amount) {
        this.transaction_id = transaction_id;
        this.amount=amount;}
abstract void processPayment();
void validateTransaction(){
    System.out.println("Transaction id:"+transaction_id);
    System.out.println("payment amount:"+amount);
    System.out.println("Payment validated");
    
}
}
class creditCard extends Payment{
    creditCard(int transaction_id,double amount){
        super(transaction_id, amount);
    }
    @Override
    void processPayment(){
       System.out.println("Processing Credit card Payment");
    }

}
class UPI extends Payment{
    UPI(int transaction_id,double amount){
    super(transaction_id,amount);
}
@Override
void processPayment(){
    System.out.println("Processing payment through upi");
}
}
class netBanking extends Payment{
     netBanking(int transaction_id,double amount){
    super(transaction_id,amount);
}
@Override
void processPayment(){
    System.out.println("Processing payment through net banking");
}
}
public class abstract6{
    public static void main(String[] args) {
        Payment p1=new creditCard(101,50000);
        Payment p2=new UPI(102,25000);
        Payment p3=new netBanking(103,30000);
        p1.validateTransaction();
        p1.processPayment();
        p2.validateTransaction();
        p2.processPayment();
        p3.validateTransaction();
        p3.processPayment();  }
}
