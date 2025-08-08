package org.dsa.leetcode.array;

public class singleNumber {
    public static void main(String[] args) {
        int[] arr = {4,2,1,2,1};
        System.out.println(Quadratic(arr));
    }

    public static int unique(int[] arr){
        int result = 0;

        for(int i: arr){
            result ^= i;
        }
        return result;
    }

    public static int Quadratic(int[] nums){
        for(int i=0; i<nums.length; i++){
            for(int j=0; j< nums.length; j++){
                if(nums[i]==nums[j] && nums[i] != -1 && i!=j){
                    nums[i]= -1;
                    nums[j]= -1;
                }
            }
            if (nums[i] != -1) return nums[i];
        }
        return -1;
    }
}
