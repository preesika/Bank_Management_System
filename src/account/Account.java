/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package account;

import strategy.InterestStrategy;

public abstract class Account {

    protected String accountNumber;
    protected String accountHolder;
    protected double balance;

    protected InterestStrategy interestStrategy;

    public Account(String accNo, String holder, double balance,
                   InterestStrategy strategy) {

        this.accountNumber = accNo;
        this.accountHolder = holder;
        this.balance = balance;
        this.interestStrategy = strategy;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {

        if(amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public double calculateInterest() {
        return interestStrategy.calculateInterest(balance);
    }

    public void showAccountDetails() {
        System.out.println(accountNumber + " - " + accountHolder +
                " Balance: " + balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}
