package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Odd Even Linked List
 *
 * <p>Given the head of a singly linked list, group all the nodes with odd 1-based indices together
 * followed by the nodes with even indices, and return the reordered list. The relative order inside
 * both the odd and even groups should remain as it was in the input. Solve in O(1) extra space and
 * O(n) time complexity.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 10^4]</li>
 *   <li>-10^6 <= Node.val <= 10^6</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [1, 2, 3, 4, 5]<br>
 *       Output: [1, 3, 5, 2, 4]<br>
 *       Explanation: Odd 1-based positions (1, 3, 5) form [1, 3, 5] and even positions (2, 4) form [2, 4]; connecting odd tail (5) to even head (2) gives [1, 3, 5, 2, 4].</li>
 *   <li>Input: head = [2, 1, 3, 5, 6, 4, 7]<br>
 *       Output: [2, 3, 6, 7, 1, 5, 4]<br>
 *       Explanation: Odd positions (1, 3, 5, 7) collect [2, 3, 6, 7] and even positions (2, 4, 6) collect [1, 5, 4]; linking 7 to 1 produces [2, 3, 6, 7, 1, 5, 4].</li>
 * </ul>
 *
 * <p>Technique practised: Reordering Linked Lists — Dual-Chain Partitioning (Odd/Even Pointers)
 * (see {@code LinkedList.md}, section "Patterns > Reordering Linked Lists > Odd-Even Linked List").
 */
public class OddEvenLinkedList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Reorders the linked list by grouping odd-indexed nodes followed by even-indexed nodes.
     *
     * @param head the head of the singly linked list
     * @return the head of the reordered list
     */
    public static ListNode oddEvenList(ListNode head) {
        // TODO: Maintain odd and even pointers, rewire next links, and append evenHead after odd tail
        return null;
    }

    public static void main(String[] args) {
        runTest("five nodes", buildList(1, 2, 3, 4, 5), List.of(1, 3, 5, 2, 4));
        runTest("seven nodes", buildList(2, 1, 3, 5, 6, 4, 7), List.of(2, 3, 6, 7, 1, 5, 4));
        runTest("two nodes", buildList(1, 2), List.of(1, 2));
        runTest("single node", buildList(9), List.of(9));
        runTest("empty list", null, List.of());
    }

    private static void runTest(String name, ListNode head, List<Integer> expected) {
        List<Integer> actual = toList(oddEvenList(head));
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
