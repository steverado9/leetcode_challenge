package com.steverado9.removeNthFromEnd;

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

    public static ListNode removeNthFromEnd(ListNode head, int n) {

        //Create a dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        //Count the total number of nodes
        int length = 0;

        ListNode current = head;

        while (current != null) {
            length++;
            current = current.next;
        }

        //Find the node before the one to remove
        int steps = length - n;

        current = dummy;

        for (int i = 0; i < steps; i++) {
            current = current.next;
        }

        //Remove the target node
        current.next = current.next.next;

        //Return the updated linked list
        return dummy.next;

    }

    public static void main(String[] args) {

        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        int n = 2;
        System.out.println(head);
        ListNode result = removeNthFromEnd(head, n);
        System.out.println(result);
    }
}
