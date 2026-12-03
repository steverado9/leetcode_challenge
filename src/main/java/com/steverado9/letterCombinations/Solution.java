package com.steverado9.letterCombinations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {

    public static List<String> letterCombinations(String digits) {

        //Create our result list
        List<String> result = new ArrayList<>();

        //Handle empty input
        if (digits == null || digits.isEmpty()) {
            return result;
        }

        //Create the dictionary for the phone mapping
        Map<Character, String> phoneMap = new HashMap<>();

        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");

        //Call our recursive method
        backtrack(digits, 0, new StringBuilder(), result, phoneMap);

        return result;
    }

    //It doesn't return a value. Instead, it modifies the result list that we passed into it.
    private static void backtrack(String digits, int index, StringBuilder current, List<String> result, Map<Character, String> phoneMap) {

        //This is our stopping condition.
        if (index == digits.length()) {

            //convert our StringBuilder into a normal Java String and saves it in our result list.
            result.add(current.toString());

            return;
        }

        //Get the current digit
        char digit = digits.charAt(index);

        //Get the letters associated with that digit
        String letters = phoneMap.get(digit);

        //Loop through all the letters
        for (int i = 0; i < letters.length(); i++) {

            //picks the current letter.
            char letter = letters.charAt(i);

            //Add a letter
            current.append(letter);

            //Move to the next digit
            backtrack(digits, index + 1, current, result, phoneMap);

            //Remove the last letter
            //cos we've finished exploring the combinations that start with that letter,
            //and now we want to try another letter.
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        String digits = "23";
        List<String> result = letterCombinations(digits);
        System.out.println(result);

    }
}
