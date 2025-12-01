package com.corejava.Exceptions;

public class InsufficentFundsException extends Exception {

    public InsufficentFundsException() {
        super("What do you want ? you don't hava money");
    }
}
