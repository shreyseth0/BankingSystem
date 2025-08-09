package app;

import bank.*;

import java.util.Scanner;

public class BankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int mainChoice;

        do {
            System.out.println(ConsoleColors.CYAN + "\n==== Welcome to Banking System ====" + ConsoleColors.RESET);
            System.out.println("1. New User - Create Account");
            System.out.println("2. Existing User - Login");
            System.out.println("0. Exit");
            System.out.print(ConsoleColors.YELLOW + "Enter choice: " + ConsoleColors.RESET);
            mainChoice = sc.nextInt();
            sc.nextLine();

            try {
                switch (mainChoice) {
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Initial Deposit: ");
                        double deposit = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Set Password: ");
                        String pass = sc.nextLine();
                        bank.createAccount(name, deposit, pass);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        String accNum = sc.next();
                        System.out.print("Enter Password: ");
                        String password = sc.next();
                        Account loggedInAcc = bank.authenticate(accNum, password);
                        System.out.println(ConsoleColors.GREEN + "Login successful! Welcome, " + loggedInAcc.getHolderName() + ConsoleColors.RESET);
                        existingUserMenu(bank, loggedInAcc, sc);
                        break;

                    case 0:
                        System.out.println(ConsoleColors.GREEN + "Thank you for using our banking system!" + ConsoleColors.RESET);
                        break;

                    default:
                        System.out.println(ConsoleColors.RED + "Invalid choice." + ConsoleColors.RESET);
                }
            } catch (AccountNotFoundException e) {
                System.out.println(ConsoleColors.RED + "Error: " + e.getMessage() + ConsoleColors.RESET);
            }
        } while (mainChoice != 0);
    }

    private static void existingUserMenu(Bank bank, Account user, Scanner sc) {
        int choice;
        do {
            System.out.println(ConsoleColors.CYAN + "\n==== Account Menu ====" + ConsoleColors.RESET);
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer Funds");
            System.out.println("4. Balance Inquiry");
            System.out.println("5. Transaction History");
            System.out.println("0. Logout");
            System.out.print(ConsoleColors.YELLOW + "Enter choice: " + ConsoleColors.RESET);
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Amount: ");
                        double depAmt = sc.nextDouble();
                        user.deposit(depAmt);
                        System.out.println(ConsoleColors.GREEN + "Deposit successful." + ConsoleColors.RESET);
                        break;
                    case 2:
                        System.out.print("Enter Amount: ");
                        double wAmt = sc.nextDouble();
                        user.withdraw(wAmt);
                        System.out.println(ConsoleColors.GREEN + "Withdrawal successful." + ConsoleColors.RESET);
                        break;
                    case 3:
                        System.out.print("Enter Receiver Account Number: ");
                        String rAccNum = sc.next();
                        System.out.print("Enter Amount: ");
                        double tAmt = sc.nextDouble();
                        Account receiver = bank.getAccount(rAccNum);
                        if (receiver != null) {
                            user.transfer(receiver, tAmt);
                            System.out.println(ConsoleColors.GREEN + "Transfer successful." + ConsoleColors.RESET);
                        } else {
                            System.out.println(ConsoleColors.RED + "Receiver account not found." + ConsoleColors.RESET);
                        }
                        break;
                    case 4:
                        System.out.println(ConsoleColors.YELLOW + "Balance: " + user.getBalance() + ConsoleColors.RESET);
                        break;
                    case 5:
                        user.showTransactionHistory();
                        break;
                    case 0:
                        System.out.println(ConsoleColors.GREEN + "Logged out successfully." + ConsoleColors.RESET);
                        break;
                    default:
                        System.out.println(ConsoleColors.RED + "Invalid choice." + ConsoleColors.RESET);
                }
            } catch (InsufficientFundsException e) {
                System.out.println(ConsoleColors.RED + "Error: " + e.getMessage() + ConsoleColors.RESET);
            }
        } while (choice != 0);
    }
}
