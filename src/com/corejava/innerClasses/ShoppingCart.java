package com.corejava.innerClasses;

public class ShoppingCart {
    private double totalAmount;

    public ShoppingCart(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    public void processPayment(payment paymentMethod) {
        paymentMethod.pay(totalAmount);
    }
}
