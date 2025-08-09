package bank;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Account {
    private String accountNumber;
    private String holderName;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        addTransaction("Account created with balance: " + initialDeposit);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("Deposited: " + amount + " | New balance: " + balance);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= balance) {
            balance -= amount;
            addTransaction("Withdrew: " + amount + " | New balance: " + balance);
        } else {
            throw new InsufficientFundsException("Withdrawal failed! Insufficient funds.");
        }
    }

    public void transfer(Account receiver, double amount) throws InsufficientFundsException {
        this.withdraw(amount);
        receiver.deposit(amount);
        addTransaction("Transferred " + amount + " to " + receiver.getAccountNumber());
    }

    public void addTransaction(String transaction) {
        transactionHistory.add(new Date() + " - " + transaction);
    }

    public void showTransactionHistory() {
        System.out.println(ConsoleColors.CYAN + "\nTransaction History for " + holderName + " (" + accountNumber + "):" + ConsoleColors.RESET);
        for (String t : transactionHistory) {
            System.out.println(ConsoleColors.YELLOW + t + ConsoleColors.RESET);
        }
    }
}
