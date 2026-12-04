package com.steverado9.removeDuplicates;

public class Solution {

    public static int removeDuplicates(int[] nums) {
        // Handle an empty array
        if (nums.length == 0) {
            return 0;
        }

        // Slow pointer
        int i = 0;

        // Fast pointer
        for (int j = 1; j < nums.length; j++) {

            // Found a new unique number
            if (nums[i] != nums[j]) {

                // Move slow pointer forward
                i++;

                // Place the unique number in its correct position
                nums[i] = nums[j];
            }
        }

        // Return the number of unique elements
        return i + 1;
    }

    public static void main(String[] args) {
        int[] nums = {1,1,2,3, 5};

        int result = removeDuplicates(nums);
        System.out.println(result);
    }
}
