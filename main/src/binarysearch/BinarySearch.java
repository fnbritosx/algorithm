package binarysearch;

import javax.swing.*;

public class BinarySearch {
    public static void main(String[] args) {
        int[] nums = {100, 200, 300, 400, 500};
        int target = 400;
        System.out.println(binarySearch(nums, target));
    }

    public static int binarySearch(int[] array, int target){
        int left = 0;
        int right = array.length -1;

        int mid;

        while (left <= right){
           mid= (left + right) / 2;

           if (array[mid] > target){
               right = mid -1;
           } else if (array[mid] < target) {
               left = mid + 1;
           }
           else return mid;
        }
        return -1;
    }
}
