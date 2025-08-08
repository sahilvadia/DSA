package org.dsa.course1.basic.bitwise;

import java.util.Scanner;

public class Converter {
    public static void main(String[] args) {

        Scanner se = new Scanner(System.in);
//        System.out.print("Enter number: ");
//        int n = se.nextInt();
//
//        System.out.println("Decimal Number : "+n);
//        System.out.println("Binary Conversion : "+toBinary(n));
//        System.out.println("total count of on bits : "+toBinaryCount(n));

        System.out.print("Enter Binary : ");
        int bin = se.nextInt();
        System.out.println("Binary Number : "+bin);
        System.out.println("Binary to Decimal : "+toDecimal(bin,0));

    }

    public static String toBinary(int i){
        StringBuilder builder = new StringBuilder();

        while (i!=0) {
            builder.append(i % 2);
            i = i>>1;
        }
        return builder.reverse().toString();
    }

    public static int toBinaryCount(int i){
        if(i==0) return 0;
        return (i & 1)+toBinaryCount(i>>1);
    }

// 1010
    public static int toDecimal(int binary,int i){
        if (binary==0) return 0;
        return  (((binary & 1) == 1 ? (int) Math.pow(2,i) : 0) + toDecimal(binary / 10, i + 1));
    }

//    public static int toDecimal(String binary,int i){
//        if (binary.isEmpty()) return 0;
//        char lastBit = binary.charAt(binary.length() - 1);
//        int bit = lastBit - '0';  // Converts '1' → 1 or '0' → 0
//
//        return (bit == 1 ? (1 << i) : 0) + toDecimal(binary.substring(0, binary.length() - 1), i + 1);    }
//}
}

//16 8 4 2 1
// 0 1 0 1 0 - 10 >> 1 : 00101 - 5
