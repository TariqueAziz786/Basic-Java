package com.corejava.method;

public class primeNumber {

    public static boolean isPrime(int x) {
        int res = 0;
        for(int i =1;i <x/2;i++) {
            if(x % i == 0) {
                res++;
            }
        }
        return res ==1;
    }
    public static void main(String[] args) {
        System.out.println(isPrime(13));
        System.out.println(isPrime(7));
        System.out.println(isPrime(333));
        System.out.println(isPrime(22));
    }
}
