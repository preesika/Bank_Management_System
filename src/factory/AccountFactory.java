/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;


import account.*;
import strategy.*;

public class AccountFactory {

    public static Account createAccount(String type,
                                        String accNo,
                                        String holder,
                                        double balance) {

        if(type.equalsIgnoreCase("SAVINGS")) {
            return new SavingsAccount(accNo, holder,
                    balance, new SavingsInterest());
        }

        else if(type.equalsIgnoreCase("CURRENT")) {
            return new CurrentAccount(accNo, holder,
                    balance, new CurrentInterest());
        }

        return null;
    }
}
