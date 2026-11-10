package com.steverado9.stringToInteger;

public class Solution {

    public static int myAtoi(String s) {

        //The index variable tells us which character we are currently looking at.
        int index = 0;

        //skip leading whitespace
        while (index < s.length() && s.charAt(index) == ' ') {
            index++;
        }

        //determine the sign
        int sign = 1;

        if (index < s.length() && s.charAt(index) == '-') {
            sign = -1;
            index++;
        } else if (index < s.length() && s.charAt(index) == '+') {
            sign = 1;
            index++;
        }

        //initialize the result
        long result = 0;

        //set the appropriate integer limit
        long limit = (sign == 1) ? Integer.MAX_VALUE : 2147483648L;

        //read digits and build the number
        while (index < s.length() && s.charAt(index) >= '0' && s.charAt(index) <= '9') {

            //convert character into an integer digit
            int digit = s.charAt(index) - '0';

            //check for overflow before multiplication
            if (result > (limit - digit) / 10) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            //Build the number
            result = result * 10 + digit;

            //Move to the next character
            index++;
        }

        //Apply the sign and return
        return (int) (result * sign);
    }

    public static void main(String[] args) {
        int result = myAtoi("   -42");
        System.out.println(result);
    }
}
