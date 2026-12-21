abstract class BankAccount {
    final int accountNumber;
    final double minimumBalance = 1000;
    double balance;
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void deposit(double money) {
        balance += money;
        System.out.println("Deposited amount: " + money);
    }
    abstract void withdraw(double money);
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    @Override
    void withdraw(double money) {
        if (balance - money >= minimumBalance) {
            balance -= money;
            System.out.println("Savings withdrawal successful: " + money);
        } else {
            System.out.println("Minimum balance should be maintained");
        }
    }
}
class CurrentAccount extends BankAccount {
    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    @Override
    void withdraw(double money) {
        if (balance >= money) {
            balance -= money;
            System.out.println("Current account withdrawal successful: " + money);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}
public class abstract2 {
    public static void main(String[] args) {
        BankAccount b1 = new SavingsAccount(101, 10000);
        BankAccount b2 = new CurrentAccount(102, 5000);
        b1.deposit(2000);
        b1.withdraw(3000);
        b1.displayBalance();
        b2.deposit(1000);
        b2.withdraw(2000);
        b2.displayBalance();
    }
}