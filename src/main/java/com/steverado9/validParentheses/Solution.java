package com.steverado9.validParentheses;

import java.util.Stack;

public class Solution {
        public static boolean isValid(String s) {

            Stack<Character> stack = new Stack<>();

            for (char c : s.toCharArray()) {

                if (c == '(' || c == '{' || c == '[') {
                    stack.push(c);
                }
                else {
                    if (stack.isEmpty()) {
                        return false;
                    }

                    char top = stack.pop();

                    if (c == ')' && top != '(') {
                        return false;
                    }

                    if (c == '}' && top != '{') {
                        return false;
                    }

                    if (c == ']' && top != '[') {
                        return false;
                    }
                }
            }

            return stack.isEmpty();

    }


    public static void main(String[] args) {
        String input = "";

        boolean result = isValid(input);
        System.out.println(result);
    }
}
