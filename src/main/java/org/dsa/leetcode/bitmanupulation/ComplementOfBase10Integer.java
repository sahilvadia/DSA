package org.dsa.leetcode.bitmanupulation;


public class ComplementOfBase10Integer {
    public static void main(String[] args){
        System.out.println(bitwiseComplement(5));
    }
//    00100 011

    public static int bitwiseComplement(int n) {
        if(n==0) return 1;
        int i = n;
        int mask = 0;

        while(i!=0){
            mask = mask << 1 | 1;
            i = i>>1;
        }
        return (~n) & mask ;
    }
}


/*  dry run
* 1. check the zero
* 2. create copy variable and mask
* 3. while copy variable not become zero iterate the loop
*       left shift the bits by 1 and put 1 in mask util copy become zero.
* 4. return Not(~n) it flip all the bits in actual variable and & with mask
*       that have same all the bits accept last bits are 1 and now with the &
*       you can get the output positive bit flipping with last bits.
*
*       n = 5  binary : 00101
*       copy = n = 5;
*       mask do left shift to add bits at the end.
*       copy do right to remove the element one by one.
*       now we made mask, using mask we apply & on actual variable
*
*       mask = 0000000.....00111 - 7
*       actual = 0000000....00101 - 5
*       ~actual flipping the bits 00010 - 2
*
*       mask :      00111 - 7
*       ~actual :   00010 - 2
*                 &_______
*                   00010 - 2
* */