package com.steverado9.validParentheses;

import java.util.Stack;

public class Solution {
        public static boolean isValid(String s) {

            //create a stack to store characters
            Stack<Character> stack = new Stack<>();

            //Loop through the string using modern for loop
            //s.toCharArray() converts the string into an array of characters.
            for (char c : s.toCharArray()) {

                //if it is an open bracket, push it into the stack
                if (c == '(' || c == '{' || c == '[') {
                    stack.push(c);
                }
                else {
                    //if stack is empty, return false cos no open brackets were pushed into the stack
                    if (stack.isEmpty()) {
                        return false;
                    }

                    //remove the most recent opening bracket in the stack and save it in top
                    char top = stack.pop();

                    //if current character c is = ")" and top is not "(" return false
                    if (c == ')' && top != '(') {
                        return false;
                    }

                    //if current character c is = "'}'" and top is not "{" return false
                    if (c == '}' && top != '{') {
                        return false;
                    }

                    //if current character c is = "]" and top is not "[" return false
                    if (c == ']' && top != '[') {
                        return false;
                    }
                }
            }

            return stack.isEmpty();

    }


    public static void main(String[] args) {
        String input = "([])";

        boolean result = isValid(input);
        System.out.println(result);
    }
}
