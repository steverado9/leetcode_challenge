package com.steverado9.longestCommonPrefix;

public class Solution {
    public static String longestCommonPrefix(String[] strs) {

        //Initialize our prefix w the first element in the array
        String prefix = strs[0];

        //the loop starts from index 1 (the second word).
        for (int i = 1; i < strs.length; i++) {

            //while current word does not start with our prefix,keep shortening the prefix.
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);

                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return prefix;
    }

    public static void main(String[] args) {

        String[] strs = {"flower", "flow", "flight"};

        String result = longestCommonPrefix(strs);
        System.out.println(result);
    }
}
