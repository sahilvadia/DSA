package org.dsa.course1.basic;

import java.util.Scanner;

public class DecimalToBinary {

    public static void main(String[] args) {
//        StringBuilder builder = new StringBuilder();
//        System.out.print("Enter Value : ");
//        Scanner se = new Scanner(System.in);
//        int n = se.nextInt();
//        while (n > 0 ){
//            int rem = n % 2;
//            builder.append(rem);
//            n /=2;
//        }
//
//        builder.reverse();
//        System.out.println(builder.toString());


//        int a =1 ;
//        int b = 2;
//
//        a = a^b;
//        System.out.println(a);
//        b= a^b;
//        System.out.println(b);
//        a = b^a;
//        System.out.println(a);
//        System.out.println(a+":::::::::"+b);

        int a = 7;
        int arr[] = {1,3,4,5,7};

//        16 8 4 2 1
//        0  0 1 0 1

//       0100 -> 0010
//       0101 -> 0010
//        System.out.println(arr[2]+(6&1));
        System.out.println();
        for(int i=0; i<arr.length; i++){
//            arr[i] = arr[i>>1];
            System.out.println(arr[i>>1]);
        }


//        System.out.println((a & 1) == 0);
        System.out.println(a & 1);
    }
}



