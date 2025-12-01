package com.corejava.method;

import java.sql.SQLOutput;

public class Test {

    public static void sumOfArr(int[] arr) {
        int res = 0;
        for(int i=0;i<arr.length;i++) {
            res += i;
        }
        System.out.println(res);
    }

    private static String upperFun(String str){
        return str.trim().toUpperCase();
    }

    private static int sum(int a, int b){
        return a + b;
    }

    private static int sum(int a, int b, int c) {
        return a + b + c;
    }



    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        sumOfArr(a);
        int[] b = {3, 6, 7, 8, 10};
        sumOfArr(b);

        String res = upperFun(" vipun ");
        System.out.println(res);
        System.out.println(sum(3, 5));
        System.out.println((sum(7,8,9)));
    }


}
