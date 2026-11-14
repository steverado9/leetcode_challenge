package com.steverado9.romanToInteger;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public static int romanToInt(String s) {

        //HashMap allows us to store information in key-value pairs.
        //Key: Roman symbol.
        //Value: Its numerical equivalent.
        Map<Character, Integer> roman = new HashMap<>();

        roman.put('I', 1);
        roman.put('V', 5);
        roman.put('X', 10);
        roman.put('L', 50);
        roman.put('C', 100);
        roman.put('D', 500);
        roman.put('M', 1000);

        //store the answer
        int result = 0;

        //Loop through the string by visiting every character in the string.
        for (int i = 0; i < s.length(); i++) {

            //Get the current character's value
            int current = roman.get(s.charAt(i));

            //checks whether there is another character after the current character.
            //and compares the current character's value with the next character's value.
            if (i + 1 < s.length() && current < roman.get(s.charAt(i + 1))) {

                //subtract
                result -= current;
            } else {

                //add
                result += current;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int result = romanToInt("MCMXCIV");
        System.out.println(result);
    }
}
