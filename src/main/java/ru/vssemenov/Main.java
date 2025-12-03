package ru.vssemenov;


import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       int first = 4;
       int second = 2;

       System.out.println("1-st exercise");
       System.out.println("first=" + first + ", second=" + second);
       System.out.println("sum = " + (first + second));
       System.out.println("diff = " + (first - second));
       System.out.println("quot = " + (first / second));
       System.out.println("mult = " + (first * second));

       int aInt = 5;
       double aDouble = 3.14;
       System.out.println("2-ed exercise");
       System.out.println("first=" + aInt + ", second=" + aDouble);
       System.out.println("result = " + ((aInt*aDouble-aInt)/aDouble));

       System.out.println("3-rd exercise");
       Random random = new Random();
       int a = random.nextInt(10);
       System.out.println("First number:" + a);
       int b = random.nextInt(10);
       System.out.println("Second number:" + b);
       if (a < b) {
           System.out.println("The first number is less");
       }
       else if (a > b) {
           System.out.println("the first number is greater");
       }
       else {
           System.out.println("The numbers are equal");
       }

       System.out.println("4-th exercise");
       byte c = 100;
       byte d = 2;
       byte e = (byte) (c * d);
       System.out.println(e);
    }
}