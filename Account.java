class BankAccount {
    int accountNumber;
    String holderName;
    double balance;
BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
        void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
   void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;
    SavingsAccount(int accountNumber, String holderName,
                   double balance, double interestRate,
                   double minimumBalance) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }
    SavingsAccount(SavingsAccount obj) {
        super(obj.accountNumber, obj.holderName, obj.balance);
        this.interestRate = obj.interestRate;
        this.minimumBalance = obj.minimumBalance;
    }
    @Override
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected: Minimum balance required");
        }
    }
   void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
    }
}
public class Account {
    public static void main(String[] args) {
        SavingsAccount s1 = new SavingsAccount(
            101, "Arun", 10000, 5, 2000
        );
        SavingsAccount s2 = new SavingsAccount(s1);
        System.out.println("Original Account");
        s1.display();
        s1.withdraw(3000);
        s1.withdraw(6000);
        s1.creditInterest();
        System.out.println("\nUpdated Account");
        s1.display();
        System.out.println("\nCopied Account");
        s2.display();
    }
}