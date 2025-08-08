package org.dsa.extra.problem;

public class XPower {
    public static void main(String[] args) {
        int n = 2;
        int p = 10;

        System.out.println(xPowerRecursive(n,p));

    }

    public static int xPowerRecursive(int number,int power){
        if(power == 0) return 1;
        return number * xPowerRecursive(number,power-1);
    }
}
