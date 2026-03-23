/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import account.Account;
import database.BankDatabase;
import factory.AccountFactory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankDatabase db = BankDatabase.getInstance();

        while(true) {

            System.out.println("\n==== BANK MENU ====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Calculate Interest");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1 -> {
                    System.out.print("Account Type (SAVINGS/CURRENT): ");
                    String type = sc.nextLine();

                    System.out.print("Account Number: ");
                    String accNo = sc.nextLine();

                    System.out.print("Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();

                    Account acc = AccountFactory.createAccount(type, accNo, name, bal);

                    if(acc != null) {
                        db.addAccount(acc);
                        System.out.println("Account Created!");
                    }
                }

                case 2 -> {
                    System.out.print("Account Number: ");
                    String dAcc = sc.nextLine();

                    Account dAccount = db.findAccount(dAcc);

                    if(dAccount != null) {
                        System.out.print("Deposit Amount: ");
                        double amt = sc.nextDouble();
                        dAccount.deposit(amt);
                    }
                }

                case 3 -> {
                    System.out.print("Account Number: ");
                    String wAcc = sc.nextLine();

                    Account wAccount = db.findAccount(wAcc);

                    if(wAccount != null) {
                        System.out.print("Withdraw Amount: ");
                        double amt = sc.nextDouble();
                        wAccount.withdraw(amt);
                    }
                }

                case 4 -> {
                    System.out.print("Account Number: ");
                    String cAcc = sc.nextLine();

                    Account cAccount = db.findAccount(cAcc);

                    if(cAccount != null) {
                        cAccount.showAccountDetails();
                    }
                }
                case 5 -> {
                    System.out.print("Account Number: ");
                    String iAcc = sc.nextLine();
                    
                    Account iAccount = db.findAccount(iAcc);
                    
                    if(iAccount != null) {
                        double interest = iAccount.calculateInterest();
                        System.out.println("Calculated Interest: " + interest);
                    } else {
                        System.out.println("Account not found!");
                    }
                }

                case 6 -> {
                    return;
                }
            }
        }
    }
}

