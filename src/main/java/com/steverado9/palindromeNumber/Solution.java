package com.steverado9.palindromeNumber;

public class Solution {

    public static boolean isPalindrome(int x) {

        // Negative numbers cannot be palindromes
        if (x < 0) {
            return false;
        }

        // Store the original number
        int original = x;

        // This will hold our reversed number
        int reversed = 0;

        // Reverse the number
        while (x > 0) {

            // Extract the last digit
            int digit = x % 10;

            // Add the digit to the reversed number
            reversed = reversed * 10 + digit;

            // Remove the last digit
            x = x / 10;
        }

        // Compare the original number with the reversed number
        return original == reversed;
    }
}
