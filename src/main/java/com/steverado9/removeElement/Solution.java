package com.steverado9.removeElement;

public class Solution {

    public static int removeElement(int[] nums, int val) {
        //input = array of nums
        //output = number of values in the array that is not val
        //process= create another array of nums.length,
        // loop through the array of nums, check if the values in the array is != val,
        // if true increase k and add the element the new array
        int[] expectedNums = new int[nums.length];

        int k = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != val) {
                expectedNums[i] = nums[i];
                k++;
            }
        }

        return k;
    }

    public static void main(String[] args) {
        int[] nums = {0,1,2,2,3,0,4,2};
        int val = 2;

        int result = removeElement(nums, val);
        System.out.println(result);
    }
}
