package com.steverado9.threeSumClosest;

import java.util.Arrays;

public class Solution {
    //Sorting + Two Pointers.

    public static int threeSumClosest(int[] nums, int target) {
        //Create a variable called closestSum to store the best answer.
        //Use a for loop to select the first number.
        //Set left and right pointers.
        //Calculate the sum of the three numbers.
        //Check whether this sum is closer to the target than our previous best.
        //If the sum is too small, move left forward.
        //If the sum is too large, move right backward.
        //If the sum equals the target, return immediately.
        //Return closestSum after checking all possibilities.

        //Sort the array.
        Arrays.sort(nums);

        //Initialize the closest sum
        //This gives us a starting point to compare other combinations against.
        int closestSum = nums[0] + nums[1] + nums[2];

        //Pick the first number
        for (int i = 0; i < nums.length - 2; i++) {

            //Initialize two pointers
            int left = i + 1;
            int right = nums.length - 1;

            //Move the two pointers
            while (left < right) {
                // Calculate the current sum
                int sum = nums[i] + nums[left] + nums[right];

                //Check if this sum is closer
                if (Math.abs(sum - target) < Math.abs(closestSum - target)) {
                    closestSum = sum;
                }

                //Move pointers
                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    return sum;
                }

            }
        }
        //Return the closest sum
        return closestSum;
    }

    public static void main(String[] args) {
        int[] nums = {-1,2,1,-4};
        int target = 1;
        int result = threeSumClosest(nums, target);
        System.out.println(result);
    }
}
