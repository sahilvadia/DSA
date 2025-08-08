package org.dsa.course1.basic.bitwise;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {41,52,35,64,56,16};
        System.out.println(binarySearch(arr));

        //        int start = 0;
//        int end = arr.length-1;
//        int n = 56;
//        while(start<=end){
//            int mid = (start+end)/2;
//
//            if(arr[mid]==n) {
//                System.out.println("Found at index: " + mid);
//                break;
//            }else if (arr[mid]<n) {
//                start = mid+1;
//            }
//            else{
//                end = mid-1;
//            }
//        }
    }

    public static int binarySearch(int[] arr){

        int start = 0;
        int end = arr.length-1;
        int element = 56;

        while(start<=end){
            int mid = (start+end)/2;

            if(arr[mid]==element) {
                return arr[mid];
            }
            else if (arr[mid]<element) {
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
    return -1;
    }
}
