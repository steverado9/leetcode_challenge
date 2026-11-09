package com.steverado9.twosum;

import java.util.Arrays;

public class Solution {

    public String twoSum( int nums[], int target) {
        for(int i = 0; i < nums.length; i++) {
            for (int j =i + 1; j < nums.length; j++) {
                if(nums[i] + nums[j] == target) {
                    return Arrays.toString(new int[]{i, j});
                };
            }
        }
        return Arrays.toString(new int[]{});
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        int target = 7;
        Solution result = new Solution();
        System.out.println(result.twoSum(nums, target));
    }
}
