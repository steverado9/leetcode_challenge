package com.steverado9.threeSum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {

    public static List<List<Integer>> threeSum(int[] nums) {
        //Use two pointers to find the other two numbers.
        //Skip duplicate values to avoid duplicate triplets.

        //Create our result list
        List<List<Integer>> result = new ArrayList();
        //Sort the array.
        Arrays.sort(nums);

        //This loop chooses our fixed number.
        //nums.length - 2 cos we need three numbers. There must be at least two elements after the fixed number.
        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate fixed numbers
            if(i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            //the other two numbers that add up to the fixed number
            int left = i + 1;
            int right = nums.length - 1;

            //This loop continues searching while the two pointers haven't crossed or met.
            while (left < right) {

                //Calculate the sum
                int sum = nums[i] + nums[left] + nums[right];

                //When the sum is zero
                if (sum == 0) {
                    //put the triplet inside the arraylist!
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    // Skip duplicate left values
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    // Skip duplicate right values
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }

                } else if (sum < 0) {
                    //We need a bigger sum, so we move left forward.
                    left++;

                } else {
                    //We need a smaller sum, so we move right backward.
                    right--;
                }
            }
        }
        //Return the result
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> result = threeSum(nums);
        System.out.println(result);
    }
}
