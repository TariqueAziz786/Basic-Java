package com.corejava.Encapsulation;

public class Test {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.deposit(-10);
        bankAccount.deposit(100);
        bankAccount.withdraw(10);
        bankAccount.deposit(1000);
        System.out.println(bankAccount.getBalance());
    }
}
