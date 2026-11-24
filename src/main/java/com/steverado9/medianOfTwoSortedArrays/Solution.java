package com.steverado9.medianOfTwoSortedArrays;

public class Solution {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        //using binary search
        //That is finding the median without actually merging the arrays

        //Always perform binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        //Initialize binary search boundaries
        int low = 0;
        int high = m;

        //find the required size of the left partition
        int half = (m + n + 1) / 2;

        while (low <= high) {

            //find partition position
            int partitionX = (low + high) / 2;
            int partitionY = half - partitionX;

            //Get the four boundary values
            int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];
            int minRightX = (partitionX == m) ? Integer.MAX_VALUE : nums1[partitionX];
            int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
            int minRightY = (partitionY == n) ? Integer.MAX_VALUE : nums2[partitionY];

            //Check whether we found the correct partition
            if (maxLeftX <= minRightY && maxLeftY <= minRightY) {

                //calculate the median
                if ((m + n) % 2 == 1) {
                    return Math.max(maxLeftX, maxLeftY);
                }

                return ((double) Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2.0;
            } else if (maxLeftX > minRightY) {
                high = partitionX - 1;
            } else {
                low = partitionX + 1;
            }
        }
        throw new IllegalArgumentException("Invalid input arrays");
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] nums2 = {9, 10};
        double result = findMedianSortedArrays(nums1, nums2);
        System.out.println(result);
    }
}
