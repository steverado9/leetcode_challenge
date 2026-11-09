package com.steverado9.addTwoNumbers;


import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

//Definition for singly-linked list.
class ListNode {

    int val;
    ListNode next;

    ListNode() {}
    ListNode(int val) {
        this.val = val;
    }
    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class Solution {

    public static ListNode addTwoNumbers(ListNode list1, ListNode list2) {

        //dummy node cos we dont know how many nodes our answer will contain.
        ListNode dummy = new ListNode(0);

        //current and dummy are referencing the same ListNode.
        ListNode current = dummy;

        //carry variable. We start with zero because we haven't added anything yet.
        int carry = 0;

        //continue while there are nodes or a carry
        while (list1 != null || list2 != null || carry != 0) {

            //get values from both lists else use 0
            int x = (list1 != null) ? list1.val : 0;
            int y = (list2 != null) ? list2.val : 0;

            //add the two values and carry
            int sum = x + y + carry;

            //calculate digit and carry
            carry = sum / 10; //return integer
            int digit = sum % 10; //return remainder

            //create a new node and attached digit to the end of current
            current.next = new ListNode(digit);

            //move current forward so that the next node can be attached after it.
            current = current.next;

            //move input lists forward
            if (list1 != null) {
                list1 = list1.next;
            }

            if (list2 != null) {
                list2 = list2.next;
            }
        }

        //Return dummy.next cos dummy starts from 0, and we want it the result to  start from the next node.
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode list1 = new ListNode(2, new ListNode(4));
        list1.next.next = new ListNode(5);
        System.out.println("list1: " + list1);

        ListNode list2 = new ListNode(5, new ListNode(6));
        list2.next.next = new ListNode(4);
        System.out.println("list2: " + list2);

        ListNode result = addTwoNumbers(list1, list2);
    }
}
