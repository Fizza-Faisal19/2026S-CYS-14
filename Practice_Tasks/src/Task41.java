class InsufficientFundsException extends Exception {

    InsufficientFundsException(String message) {
        super(message);
    }
}

class Account {

    double balance;

    Account(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient Funds"
            );
        }

        balance = balance - amount;

        System.out.println("Withdrawal Successful");
        System.out.println("Balance: " + balance);
    }
}

public class Task41 {

    static int showFinally() {

        try {
            System.out.println("Inside Try Block");
            return 10;
        }

        finally {
            System.out.println("Finally Block Executed");
        }
    }

    public static void main(String[] args) {

        Account account = new Account(1000);

        try {
            account.withdraw(1500);
        }

        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        int result = showFinally();

        System.out.println("Returned Value: " + result);
    }
}