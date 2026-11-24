package com.steverado9.mergeTwoSortedLists;

import java.util.Arrays;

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

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        //create a dummy node
        ListNode dummy = new ListNode(-1);

        //Tail keeps track of the last node
        //Whenever we add a new node, we'll move tail forward.
        //created a reference of dummy as tail;
        ListNode tail = dummy;

        // Compare nodes while both lists have nodes
        //Keep running the loop as long as BOTH lists have nodes.
        while (list1 != null && list2 != null) {

            if(list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }

            //Move tail forward
            tail = tail.next;
        }

        // Attach whichever list still has nodes
        if (list1 != null) {
            tail.next = list1;
        } else {
            tail.next = list2;
        }

        //Return the merged list
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode list1 = new ListNode(2, new ListNode(4));
        ListNode list2 = new ListNode(3, new ListNode(6));
        ListNode result = mergeTwoLists(list1, list2);
        System.out.println(result);
    }
}
