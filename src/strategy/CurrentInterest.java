/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategy;


public class CurrentInterest implements InterestStrategy {

    @Override
    public double calculateInterest(double balance) {
        return balance * 0.02;
    }
}
