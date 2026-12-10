package com.steverado9.indexOfFirstOccurrenceString;

public class Solution {

    public static int strStr(String haystack, String needle) {

        // If needle is longer than haystack, it cannot exist inside it
        if (needle.length() > haystack.length()) {
            return -1;
        }

        // Try every possible starting position
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {

            int j = 0;

            // Compare characters in both strings
            while (j < needle.length() && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }

            // If every character matched, return the starting index
            if (j == needle.length()) {
                return i;
            }
        }

        //No match was found
        return -1;
    }

    public static void main(String[] args) {
        String needle = "sad";
        String haystack = "sadbutsad";

        int result = strStr(haystack, needle);
        int result2 = strStr("leetcode", "leeto");
        int result3 = strStr("banana", "ana");

        System.out.println(result);
        System.out.println(result2);
        System.out.println(result3);
    }
}
