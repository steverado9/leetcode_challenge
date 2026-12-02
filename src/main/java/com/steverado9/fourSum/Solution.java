package com.steverado9.fourSum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        //we fix two numbers, then use tw. pointers to find the remaining two.
        List<List<Integer>> result = new ArrayList<>();

        // Step 1: Sort the array
        Arrays.sort(nums);

        int n = nums.length;

        // Step 2: First loop - select the first number
        for (int i = 0; i < n - 3; i++) {

            // Skip duplicate first numbers
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Step 3: Second loop - select the second number
            for (int j = i + 1; j < n - 2; j++) {

                // Skip duplicate second numbers
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                // Step 4: Initialize two pointers
                int left = j + 1;
                int right = n - 1;

                // Step 5: Find the remaining two numbers
                while (left < right) {

                    long sum = (long) nums[i] + nums[j]
                            + nums[left] + nums[right];

                    if (sum == target) {

                        // We found a valid quadruplet
                        result.add(Arrays.asList(
                                nums[i], nums[j], nums[left], nums[right]
                        ));

                        // Skip duplicate left values
                        while (left < right &&
                                nums[left] == nums[left + 1]) {
                            left++;
                        }

                        // Skip duplicate right values
                        while (left < right &&
                                nums[right] == nums[right - 1]) {
                            right--;
                        }

                        // Move both pointers
                        left++;
                        right--;

                    } else if (sum < target) {

                        // Sum is too small
                        left++;

                    } else {

                        // Sum is too large
                        right--;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 0, -1, 0, -2, 2};
        int target = 0;
        fourSum(nums, target);
    }
}
