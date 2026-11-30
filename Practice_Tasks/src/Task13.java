class BankAccount {

    private double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else if (amount <= 0) {
            System.out.println("Invalid amount");
        } else {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        }
    }

    double getBalance() {
        return balance;
    }
}

public class Task13 {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        account.deposit(500);
        System.out.println("Balance: " + account.getBalance());

        account.withdraw(200);
        System.out.println("Balance: " + account.getBalance());

        account.withdraw(2000);
        System.out.println("Balance: " + account.getBalance());

        account.deposit(300);
        System.out.println("Balance: " + account.getBalance());

        account.withdraw(400);
        System.out.println("Balance: " + account.getBalance());
    }
}