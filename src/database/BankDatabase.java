/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

/**
 *
 * @author ashen
 */
import account.Account;
import java.util.ArrayList;
import java.util.List;

public class BankDatabase {

    private static BankDatabase instance;

    private List<Account> accounts = new ArrayList<>();

    private BankDatabase() {}

    public static BankDatabase getInstance() {

        if(instance == null) {
            instance = new BankDatabase();
        }

        return instance;
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public Account findAccount(String accNo) {

        for(Account acc : accounts) {
            if(acc.getAccountNumber().equals(accNo)) {
                return acc;
            }
        }

        return null;
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}
