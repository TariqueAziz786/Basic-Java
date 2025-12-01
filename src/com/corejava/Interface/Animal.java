package com.corejava.Interface;

public interface Animal {
    public static final int MAX_AGE = 160;

     void eat();

    void sleep();
    public static void info() {
        System.out.println("This is an animal interface.");
    }

    default void run() {
        System.out.println("Animal is running.");
    }

}

