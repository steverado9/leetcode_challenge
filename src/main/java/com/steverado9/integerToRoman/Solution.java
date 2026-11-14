package com.steverado9.integerToRoman;

public class Solution {
    //Find the largest Roman numeral value that can fit into the remaining number, append its symbol, subtract its value, and repeat until the number becomes zero.


    public static String intToRoman(int num) {

        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        //StringBuilder allows us to append characters or strings efficiently.
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < values.length; i++) {

            while (num >= values[i]) {

                result.append(symbols[i]);

                num -= values[i];
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String result = intToRoman(1994);
        System.out.println(result);
    }
}
