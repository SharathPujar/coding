package com.example.coding.datastructures.linkedlist.exercises.must;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Reverse Linked List
 *
 * <p>Given the head of a singly linked list, reverse the list in-place, and return the new head.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 5000]</li>
 *   <li>-5000 <= Node.val <= 5000</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [1, 2, 3, 4, 5]<br>
 *       Output: [5, 4, 3, 2, 1]<br>
 *       Explanation: Reversing each next pointer (null <- 1 <- 2 <- 3 <- 4 <- 5) makes 5 the new head and produces [5, 4, 3, 2, 1].</li>
 *   <li>Input: head = [1, 2]<br>
 *       Output: [2, 1]<br>
 *       Explanation: Redirecting 1.next = null and 2.next = 1 reverses the two-node chain to [2, 1].</li>
 * </ul>
 *
 * <p>Technique practised: Reversal Problems — Three-Pointer Iterative Reversal
 * (see {@code LinkedList.md}, section "Patterns > Reversal Problems > Reverse the Entire Linked List").
 */
public class ReverseLinkedList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    /**
     * Reverses a singly linked list and returns the new head.
     *
     * @param head the head of the singly linked list
     * @return the head of the reversed list
     */
    public static ListNode reverseList(ListNode head) {
        // TODO: Reverse node next pointers using prev, curr, and next references
        return null;
    }

    public static void main(String[] args) {
        runTest("five nodes", buildList(1, 2, 3, 4, 5), List.of(5, 4, 3, 2, 1));
        runTest("two nodes", buildList(1, 2), List.of(2, 1));
        runTest("single node", buildList(42), List.of(42));
        runTest("empty list", null, List.of());
    }

    private static void runTest(String name, ListNode head, List<Integer> expected) {
        List<Integer> actual = toList(reverseList(head));
        boolean passed = Objects.equals(expected, actual);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                passed ? "PASS" : "FAIL", name, expected, actual);
    }

    private static ListNode buildList(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    private static List<Integer> toList(ListNode head) {
        List<Integer> result = new ArrayList<>();
        ListNode curr = head;
        int guard = 0;
        while (curr != null && guard++ < 1000) {
            result.add(curr.val);
            curr = curr.next;
        }
        return result;
    }
}
