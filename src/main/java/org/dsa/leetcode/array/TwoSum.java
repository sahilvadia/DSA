package org.dsa.leetcode.array;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr ={7,2,11,5,3};
        int taget = 13;
        int[] result = twoSumMap(arr,taget);
        System.out.print("[");
        for (int index: result){
            System.out.print(index+", ");
        }
        System.out.print("\b\b]");
    }

    public static int[] twoSumMap(int[] nums, int target){
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(nums[i], i);
        }
        return new int[0];
    }

    public static int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        for (int i=0; i<nums.length-1; i++){
            for (int j=i+1; j< nums.length; j++){
                if(nums[i]+nums[j]==target){
                    arr[0]=i;
                    arr[1]=j;
                    return arr;
                }
            }
        }
        return arr;
    }


}
