package com.steverado9.reverseInteger;

public class Solution {
    public static int reverse(int x) {

        int reversed = 0;

        //Keep executing the code as long as x is not zero.
        //Every iteration removes one digit from x.
        //Eventually, x becomes zero, and the loop stops
        while (x != 0) {

            // Extract the last digit
            int digit = x % 10;

            // Check for positive overflow
            if (reversed > Integer.MAX_VALUE / 10 || (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            //Check for negative overflow
            if (reversed < Integer.MIN_VALUE /10 || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            // Add the digit to the reversed number
            reversed = reversed * 10 + digit;

            // Remove the last digit from x
            x = x / 10;
        }

        return reversed;
    }

    public static void main(String[] args) {

        int result = reverse(210);
        System.out.println(result);
    }
}
