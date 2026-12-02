package com.steverado9.medianOfTwoSortedArrays;

public class Solution {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        //Get the lengths of both arrays
        int m = nums1.length;
        int n = nums2.length;

        //Create a new array to hold both arrays
        int[] merged = new int[m + n];

        //Create pointers for each array m, n, merged
        int i = 0;
        int j = 0;
        int k = 0;

        //Merge both arrays in sorted order
        //Keep looping as long as BOTH arrays still have elements to compare.
        while (i < m && j < n) {

            if (nums1[i] < nums2[j]) {
                merged[k] = nums1[i];
                i++;
            } else {
                merged[k] = nums2[j];
                j++;
            }

            k++;
        }

        //Copy remaining elements from nums1
        while (i < m) {
            merged[k] = nums1[i];
            i++;
            k++;
        }

        //Copy remaining elements from nums2
        while (j < n) {
            merged[k] = nums2[j];
            j++;
            k++;
        }

        //Find the median
        int total = merged.length;

        if (total % 2 == 1) {
            return merged[total / 2];
        } else {
            int middle1 = merged[total / 2 - 1];
            int middle2 = merged[total / 2];

            return (middle1 + middle2) / 2.0;
        }

    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] nums2 = {9, 10};
        double result = findMedianSortedArrays(nums1, nums2);
        System.out.println(result);
    }
}
