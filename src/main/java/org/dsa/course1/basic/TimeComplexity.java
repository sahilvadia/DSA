package org.dsa.course1.basic;

public class TimeComplexity {

    public static void main(String[] args) {

//        BigO(1)

        int arr[] = {41,52,35,64,56,16};
//        System.out.println(arr[0]);

//        for(int i=0 ; i<arr.length; i++){ // TC : O(n) | SC : O(1)
//            if(arr[i]==56){
//                System.out.println("Found at the index of: "+i);
//            }
//        }

        // optimize the code
        // Binary search

        int start = 0;          // TC : O(1) | SC : O(1)
        int end = arr.length-1; // TC : O(1) | SC : O(1)
        int n = 56;             // TC : O(1) | SC : O(1)

        while(start<=end){      // TC : O(log n) | SC : O(n)
            int mid = (start + end ) /2;  // TC : O(1) | SC : O(1)

            if(arr[mid] == n){
                System.out.println("Found at the index of: "+mid);
                break;
            }else if(arr[mid] < n){
                start = mid + 1; // TC : O(1) | SC : O(1)
            }else {
                end = mid - 1; // TC : O(1) | SC : O(1)
            }
        }

        // TC : O(log n)
        // SC : O(1)

    }
}
