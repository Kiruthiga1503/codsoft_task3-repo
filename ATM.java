import java.util.*;

class BankAccount {
    double balance;
    BankAccount(double bal) { balance = bal; }
    void deposit(double amt) { balance += amt; }
    void withdraw(double amt) { if (amt <= balance) balance -= amt; else System.out.println("Insufficient funds"); }
    double getBalance() { return balance; }
}

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount(1000);
        while (true) {
            System.out.println("1.Deposit  2.Withdraw  3.Check Balance  4.Exit");
            int ch = sc.nextInt();
            if (ch == 4) break;
            System.out.print("Enter amount: ");
            double amt = (ch == 3) ? 0 : sc.nextDouble();
            switch (ch) {
                case 1 -> acc.deposit(amt);
                case 2 -> acc.withdraw(amt);
                case 3 -> System.out.println("Balance: " + acc.getBalance());
            }
        }
    }
}