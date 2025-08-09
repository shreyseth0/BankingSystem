package bank;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Bank {
    private Map<String, Account> accounts = new HashMap<>();
    private Map<String, String> passwords = new HashMap<>();
    private Random rand = new Random();

    public String generateAccountNumber() {
        return "AC" + (10000 + rand.nextInt(90000));
    }

    public Account createAccount(String holderName, double initialDeposit, String password) {
        String accNum = generateAccountNumber();
        Account acc = new Account(accNum, holderName, initialDeposit);
        accounts.put(accNum, acc);
        passwords.put(accNum, password);
        System.out.println(ConsoleColors.GREEN + "Account created successfully! Account Number: " + accNum + ConsoleColors.RESET);
        return acc;
    }

    public Account authenticate(String accNumber, String password) throws AccountNotFoundException {
        if (!accounts.containsKey(accNumber)) {
            throw new AccountNotFoundException("Account not found!");
        }
        if (!passwords.get(accNumber).equals(password)) {
            throw new AccountNotFoundException("Invalid password!");
        }
        return accounts.get(accNumber);
    }

    public Account getAccount(String accNumber) {
        return accounts.get(accNumber);
    }
}
