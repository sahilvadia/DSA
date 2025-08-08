package org.dsa.extra.problem;

import org.w3c.dom.ls.LSOutput;

public class Factorial {
    public static void main(String[] args) {
//        System.out.println(fact(15L));
        System.out.println(printN(5));
        System.out.println(sum(5));
    }


    public static int printN(int n){
        if (n==1)return 1;
        System.out.print(n +" ");
       return printN(n-1);
    }

    public static long sum(long n){
        return n==1 ? 1 : n + sum(n-1);
    }

    public static long fact(long n){
        return n<=1 ? 1 : n * fact(n-1);
    }

}
