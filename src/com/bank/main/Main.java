package com.bank.main;

import com.bank.service.BankService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BankService service = new BankService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n======================================");
            System.out.println("      BANK MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.println("======================================");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Balance: ");
                    double bal = sc.nextDouble();

                    service.create(name, bal);
                    break;

                case 2:
                    System.out.print("Enter Account ID: ");
                    int id1 = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double amt1 = sc.nextDouble();

                    service.deposit(id1, amt1);
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    int id2 = sc.nextInt();

                    System.out.print("Enter Withdraw Amount: ");
                    double amt2 = sc.nextDouble();

                    service.withdraw(id2, amt2);
                    break;

                case 4:
                    System.out.print("Enter Account ID: ");
                    int id3 = sc.nextInt();

                    service.checkBalance(id3);
                    break;

                case 5:
                    service.viewAllAccounts();
                    break;

                case 6:
                    System.out.println("\nThank You For Using Banking System.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("\nInvalid Choice! Please Try Again.");
            }
        }
    }
}