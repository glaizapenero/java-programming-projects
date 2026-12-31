
package com.glaiza.javasystem.console;

abstract class BankAccount { 
    protected double balance;
    protected double maxBalance;

    // Constructor
    public BankAccount(double initialBalance, double maxBalance) {
        this.balance = initialBalance;
        this.maxBalance = maxBalance;
    }

    // Transformers
    public abstract void Deposit(double amount);
    public abstract void Withdraw(double amount);

    // Observers
    public abstract double Account_Balance();
    public abstract boolean isAccountEmpty();
    public abstract boolean isAccountFull();
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(double initialBalance, double maxBalance) {
        super(initialBalance, maxBalance);
    }

    @Override
    public void Deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
        } else if (balance + amount > maxBalance) {
            System.out.println("Deposit failed: Maximum balance exceeded.");
        } else {
            balance += amount;
            System.out.printf("Deposit successful: PHP %.2f%n", amount);
        }
    }

    @Override
    public void Withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Withdrawal failed: Insufficient funds.");
        } else {
            balance -= amount;
            System.out.printf("Withdrawal successful: PHP %.2f%n", amount);
        }
    }

    @Override
    public double Account_Balance() {
        return balance;
    }

    @Override
    public boolean isAccountEmpty() {
        return balance == 0;
    }

    @Override
    public boolean isAccountFull() {
        return balance == maxBalance;
    }
}

public class Main {

    public static void main(String[] args) {

        SavingsAccount account = new SavingsAccount(0.00, 1000.00);

        System.out.println("===== BANK ACCOUNT TRANSACTION =====");
        System.out.printf("Initial Balance: PHP %.2f%n",
                account.Account_Balance());

        System.out.println("\n--- DEPOSIT() ---");
        account.Deposit(300.00);

        System.out.println("\n--- WITHDRAWAL() ---");
        account.Withdraw(100.00);

        System.out.println("\n--- ACCOUNT_BALANCE() ---");
        System.out.printf("Current Balance: PHP %.2f%n",
                account.Account_Balance());

        System.out.println("\n--- isAccountEmpty() ---");
        System.out.println("Is account empty? "
                + account.isAccountEmpty());

        System.out.println("\n--- isAccountFull() ---");
        System.out.println("Is account full? "
                + account.isAccountFull());

        System.out.println("\n--- TEST FULL ACCOUNT ---");
        account.Deposit(800.00);
        System.out.println("Is account full? "
                + account.isAccountFull());

        System.out.println("\n--- TEST EMPTY ACCOUNT ---");
        account.Withdraw(1000.00);
        System.out.printf("Current Balance: PHP %.2f%n",
                account.Account_Balance());
        System.out.println("Is account empty? "
                + account.isAccountEmpty());
    }
}
