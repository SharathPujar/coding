package com.example.coding.datastructures.linkedlist.exercises;

/**
 * Problem: Palindrome Linked List
 *
 * <p>Given the head of a singly linked list, return {@code true} if it is a palindrome or
 * {@code false} otherwise. Aim for O(n) time and O(1) extra space.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [1, 10^5]</li>
 *   <li>0 <= Node.val <= 9</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [1, 2, 2, 1] -> Output: true</li>
 *   <li>Input: head = [1, 2] -> Output: false</li>
 * </ul>
 *
 * <p>Technique practised: Palindrome Linked List — Slow/Fast Midpoint + Second-Half Reversal
 * (see {@code LinkedList.md}, section "Patterns > Palindrome Linked List > Check if a Linked List is a Palindrome").
 */
public class PalindromeLinkedList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Checks whether the values of the linked list form a palindrome.
     *
     * @param head the head of the singly linked list
     * @return {@code true} if the list is a palindrome, {@code false} otherwise
     */
    public static boolean isPalindrome(ListNode head) {
        // TODO: Find the middle with slow/fast pointers, reverse the second half, and compare
        return false;
    }

    public static void main(String[] args) {
        runTest("even length palindrome", buildList(1, 2, 2, 1), true);
        runTest("odd length palindrome", buildList(1, 2, 3, 2, 1), true);
        runTest("not palindrome", buildList(1, 2), false);
        runTest("single node", buildList(7), true);
        runTest("non-palindrome odd", buildList(1, 2, 3, 4, 1), false);
    }

    private static void runTest(String name, ListNode head, boolean expected) {
        boolean actual = isPalindrome(head);
        boolean passed = (expected == actual);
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
}
