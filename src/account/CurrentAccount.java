/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package account;


import strategy.InterestStrategy;

public class CurrentAccount extends Account {

    public CurrentAccount(String accNo, String holder,
                          double balance, InterestStrategy strategy) {

        super(accNo, holder, balance, strategy);
    }
}
