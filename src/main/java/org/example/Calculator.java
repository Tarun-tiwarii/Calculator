package org.example;

public class Calculator {


    public static int AddTwoNumber(int a, int b){
        return a+b;
    }


    public static int SubtractTwoNumber(int a, int b){
        return a-b;
    }

    public static int MultiplyTwoNumber(int a, int b){
        return a*b;
    }

    public static int DivideTwoNumber(int a, int b){
        return a/b;
    }

    public static int AddAllNumbers(int... numbers){
        int sum=0;
        for(int n : numbers){
            sum+=n;
        }
        return sum;
    }



}
