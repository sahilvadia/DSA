package org.dsa.leetcode.array;

import java.util.Arrays;

public class SortColor {
    public static void main(String[] args) {
        //first count the number of repetition values.
        //add into array by sequence

        int[] arr={0,2,1,1,2,0,0,1,2};
        int[] sort = sortColor(arr);

        Arrays.stream(sort).forEach(System.out::print);
    }

    private static int[] sortColor(int[] arr) {
        int lo = 0;
        int high = arr.length-1;
        int i=0;

        while (i<=high){
            if(arr[i]==1) i++;
            else if (arr[i]==0) {
                int temp = arr[i];
                arr[i] = arr[lo];
                arr[lo] = temp;
                lo++;
                i++;
            }else{
                int temp = arr[i];
                arr[i] = arr[high];
                arr[high]=temp;
                high--;
            }
        }

        return arr;
    }
}
