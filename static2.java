class BankAccount {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void calculateInterest() {
        double interest = balance * interestRate / 100;
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + interest);
    }
    static void changeInterestRate(double newRate) {
        interestRate = newRate;
    }
    static void displayInterest(double balance) {
        double interest = balance * interestRate / 100;
        System.out.println("Interest for given balance: " + interest);
    }
}
public class static2 {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);
        System.out.println("Before changing interest rate:");
        a1.calculateInterest();
        a2.calculateInterest();
        BankAccount.changeInterestRate(8.0);
        System.out.println("After changing interest rate:");
        a1.calculateInterest();
        a2.calculateInterest();
        BankAccount.displayInterest(15000);
    }
}
