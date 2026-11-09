package com.steverado9.lengthOfLongestSubstring;

import java.util.HashSet;
import java.util.Set;

public class Solution {

    public static int lengthOfLongestSubstring(String s) {
        //using the sliding window technique

        //create our hashset to store characters currently inside our window.
        Set<Character> characters = new HashSet<>();

        //our window starts at index 0.
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            while (characters.contains(s.charAt(right))) {
                characters.remove(s.charAt(left));
                left++;
            }

            characters.add(s.charAt(right));

            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {

        lengthOfLongestSubstring("abcabcbb");
    }
}
