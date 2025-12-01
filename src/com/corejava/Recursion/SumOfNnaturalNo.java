package com.corejava.Recursion;

public class SumOfNnaturalNo {
    public static void main(String[] args) {
        System.out.println(naturalNo(6));
    }
    public static int naturalNo(int n) {
        if(n==1) {
            return 1;
        }
        return n + naturalNo(n-1);
    }
}
