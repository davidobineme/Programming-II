package bank;

public class BankAccount {
    private double balance = 500.00;

    public void deposit() {
        System.out.println("Deposit successful");
    }

    public void showBalance() {
        System.out.printf("%.2f%n", balance);
    }
}
