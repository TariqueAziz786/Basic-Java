package com.corejava.innerClasses;

public class CreditCard implements payment{

    private String creditCardNumber;

    public CreditCard(String creditCardNumber) {
        this.creditCardNumber = creditCardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("paid " + amount + " using Credit Card.");

    }
}
