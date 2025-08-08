package org.dsa.leetcode.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class InsertionArray {
    public static void main(String[] args) {

        int[] arr1 ={1,3,4,5,2};
        int[] arr2 ={1,3,3,4,5,6,7};


        int[] arr = optInsertionArray(arr1,arr2);

        for(int i: arr){
            System.out.print(i);
        }

    }

    public static int[] optInsertionArray(int[] arr1,int[] arr2){
        Set<Integer> insertionElement = new HashSet<>();
        int i=0;
        int j=0;
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        while(i<arr1.length && j< arr2.length){
            if(arr1[i]==arr2[j]){
                insertionElement.add(arr1[i]);
                i++;
                j++;
            } else if (arr1[i]<arr2[j]) {
                i++;
            }else{
                j++;
            }
        }

        return insertionElement.stream().mapToInt(Integer::intValue).toArray();
    }


        public static int[] insertionArray(int[] arr1,int[] arr2){
        Set<Integer> insertionElement = new HashSet<>();
        int[] arr;

            for (int k : arr1) {
                for (int j = 0; j < arr2.length; j++) {
                    if (k == arr2[j]) {
                        insertionElement.add(arr2[j]);
                        j++;
                    }
                }
            }
        return  insertionElement.stream().mapToInt(Integer::intValue).toArray();
    }
}
