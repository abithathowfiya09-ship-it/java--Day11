class BankAccount {

    private String name;
    private String accountNumber;
    private double balance;
    private String pin;

    BankAccount(String name, String accountNumber,
                double balance, String pin) {

        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }

    String getName() {
        return name;
    }

    double getBalance() {
        return balance;
    }

    boolean checkPin(String p) {
        return pin.equals(p);
    }

    void withdraw(double amount) {
        balance = balance - amount;
    }

    void deposit(double amount) {
        balance = balance + amount;
    }
}

class UPIPayment {

    void transfer(BankAccount sender, BankAccount receiver,
                  String pin, double amount) {

        if (!sender.checkPin(pin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Invalid UPI PIN");
        }

        else if (amount <= 0) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Invalid Amount");
        }

        else if (sender.getBalance() < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Insufficient Balance");
        }

        else {
            sender.withdraw(amount);
            receiver.deposit(amount);

            System.out.println("UPI Transaction Successful");
            System.out.println("Sender: " + sender.getName());
            System.out.println("Receiver: " + receiver.getName());
            System.out.println("Transferred Amount: " + amount);
        }

        System.out.println("Sender Balance: " + sender.getBalance());
        System.out.println("Receiver Balance: " + receiver.getBalance());
    }
}

class DebitCardPayment {

    void pay(BankAccount account, double amount) {

        if (amount > 0 && account.getBalance() >= amount) {

            account.withdraw(amount);

            System.out.println("Debit Card Payment Successful");
            System.out.println("Remaining Balance: " + account.getBalance());
        }

        else {
            System.out.println("Debit Card Payment Failed");
        }
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(
            "Saran", "ACC101", 20000, "1111"
        );

        BankAccount a2 = new BankAccount(
            "Arun", "ACC102", 5000, "2222"
        );

        UPIPayment upi = new UPIPayment();

        upi.transfer(a1, a2, "1111", 3000);

        System.out.println();

        DebitCardPayment card = new DebitCardPayment();

        card.pay(a1, 2000);
    }
}