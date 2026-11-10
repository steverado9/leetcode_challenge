package com.steverado9.longestPalindrome;

public class Solution {

    public static String longestPalindrome(String s) {
        //Expand Around Center approach

        int start = 0; //This stores the starting index of our longest palindrome.
        int maxLength = 0; //This stores the length of our longest palindrome.

        //loop through the string
        for (int i = 0; i < s.length(); i++) {

            //Check for odd-length palindromes
            //We are passing the same index twice.
            //Because we want to check for a palindrome with one character at its center.
            int len1 = expandAroundCenter(s, i, i);

            //Check for even-length palindromes
            //Instead of passing the same index twice, we pass two neighboring indexes.
            //Because we want to check whether two neighboring characters form an even-length palindrome.
            int len2 = expandAroundCenter(s, i, i + 1);

            //Compares the two palindrome lengths
            //We want whichever is bigger.
            int len = Math.max(len1, len2);

            //Update our longest palindrome
            if (len > maxLength) {
                maxLength = len;

                //It calculates the starting index of the palindrome.
                start = i - (len - 1) / 2;
            }
        }
        //Return the actual substring
        return s.substring(start, start + maxLength);
    }

    private static int expandAroundCenter(String s, int left, int right) {

        //conditions in the while loop
        //The left pointer must not move outside the beginning of the string.
        //The right pointer must not move outside the end of the string.
        //The last one checks whether the characters on both sides are equal.
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        //Return the palindrome's length
        return right - left - 1;
    }

    public static void main(String[] args) {

        String result = longestPalindrome("babad");
        String result2 = longestPalindrome("cbbd");
        System.out.println(result);
        System.out.println(result2);
    }
}
