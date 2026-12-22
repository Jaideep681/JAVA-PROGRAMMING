// Program:- Bank Account Class

public class BankAccount {

    String accountHolder;
    double balance;

    void deposit(double amount) {

        balance += amount;
    }

    void withdraw(double amount) {

        balance -= amount;
    }

    void display() {
        System.out.println("Account Holder name = "+accountHolder);
        System.out.println("Balance = " + balance);
    }

    public static void main(String[] args) {

        BankAccount acc = new BankAccount();
        acc.accountHolder="Jaideep Paul";
        acc.deposit(500000);
        acc.withdraw(100000);

        acc.display();
    }
}