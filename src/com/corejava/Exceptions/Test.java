package com.corejava.Exceptions;

import com.corejava.Static.Student;

public class Test {
    public static void main(String[] args) {
        int[] numerators = {10, 200, 50, 60};
        int[] denominator = {2, 10, 0, 5};
        for(int i=0;i<numerators.length;i++) {
            System.out.println(divide(numerators[i], denominator[i]));
        }
        System.out.println("good job");
    }
    public static int divide(int a , int b) {
       try {
           Student student = null;
           student.setId(123);
           System.out.println(student.getId());
           return a/b;
       }catch(NullPointerException e){
           System.out.println("Null pointer exception : (");
           return -1;
       } catch (ArithmeticException e) {
           System.out.println("Arithmatic exception");
           return -1;
       } catch (Exception e) {
           System.out.println(e);
           return -1;
       }
    }
}
