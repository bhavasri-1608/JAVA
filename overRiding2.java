class BankAccount {
    int accountNumber;
    double balance;
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public double withdraw(double amount) {
        return balance;
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance -= amount;
            System.out.println("Savings Account Balance: " + balance);
        } else {
            System.out.println("Minimum balance of 5000 must be maintained");
        }
        return balance;
    }
}
class CurrentAccount extends BankAccount {
    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance -= amount;
            System.out.println("Current Account Balance: " + balance);
        } else {
            System.out.println("Overdraft limit exceeded");
        }
        return balance;
    }
}
class SeniorCitizenAccount extends BankAccount {
    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance -= amount;
            System.out.println("Senior Citizen Account Balance: " + balance);
        } else {
            System.out.println("Withdrawal limit exceeded");
        }
        return balance;
    }
}
public class overRiding2 {
    public static void main(String[] args) {
        BankAccount b;
        b = new SavingsAccount(101, 20000);
        b.withdraw(10000);
        b = new CurrentAccount(102, 30000);
        b.withdraw(70000);
        b = new SeniorCitizenAccount(103, 15000);
        b.withdraw(16000);
    }
}

