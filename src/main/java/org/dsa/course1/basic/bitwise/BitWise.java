package org.dsa.course1.basic.bitwise;

import java.util.Arrays;

public class BitWise {

    public static void main(String[] args) {

//        16 8 4 2 1

        int a = 3; // 00011
        int b = 4; // 00100
//        not b(~b) 2's complement apply on this.
//        ~ 00000000...00100 -> 11111111...11011 -> 1=" - " -> - 000000...00100 + 1 = - 00000...00100 = -5

//        System.out.println(~b);

//        XOR ^ both bits are same give 0 and both are different it give 1
        // 0 ^ 0 = 0
        // 1 ^ 0 = 1
        // 0 ^ 1 = 1
        // 1 ^ 1 = 0
        // a = 3 - 00011
        // b = 4 - 00100
        // --------------
        // xor = 7   111
//        System.out.println(a^b);


//        swap two number without 3 variable
//        a= a^b;
//        b= a^b;
//        a= a^b;

//      explanation
//      a = a^b -> a = 3 ^ 4;

//        System.out.println(a+ ":::"+b);

//        System.out.println(10<< 2 );
//
//        int num = 11;
//        System.out.println("Total 1 bits in data : "+hammingWeight(num));


//        counting bits

        Arrays.stream(countBits(5)).forEach(System.out::print);

//        System.out.println(hammingWeight(b));

    }


//    normal way
//    public static int hammingWeight(int n) {
//        int count =0;
//        while(n>0){
//            int rem = n % 2;
//            if(rem==1){
//                count++;
//            }
//            n /=2;
//        }
//        return count;
//
//
//    }

    // using bitwise operator
    public static int hammingWeight(int n) {
        if(n==0) return 0;
        return (n & 1) + hammingWeight(n>>1);
    }


//    public static int[] countBits(int n) {
//        int[] arr = new int[n+1];
//        for(int i=0; i<arr.length; i++){
//            arr[i]= hammingWeight(i);
//        }
//        return arr;
//    }

    public static int[] countBits(int n) {
        int[] arr = new int[n+1];
//        arr[0] = 0;
        for (int i = 0; i <arr.length; i++) {
//            System.out.println(arr[i >> 1]+" + "+(i & 1)+"::"+(arr[i >> 1] + (i & 1)));
            arr[i] = arr[i >> 1] + (i & 1);
        }
        return arr;
    }

}

//5 -> 00101 >> 1 -> 00010 = 2
//6 -> 00110 >> 1 -> 00011 = 3

//00101 ^ 00101 -> 00000