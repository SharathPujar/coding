package com.example.coding.datastructures.linkedlist.exercises.must;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Reorder List
 *
 * <p>You are given the head of a singly linked list {@code L0 -> L1 -> ... -> Ln-1 -> Ln}.
 * Reorder the list in-place to follow the form:
 * {@code L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 -> ...}.
 * You may not modify the values in the list's nodes; only nodes themselves may be changed.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [1, 5 * 10^4]</li>
 *   <li>1 <= Node.val <= 1000</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [1, 2, 3, 4]<br>
 *       Output: [1, 4, 2, 3]<br>
 *       Explanation: Split into [1, 2] and [3, 4], reverse the second half to [4, 3], and interleave alternately (1 -> 4 -> 2 -> 3).</li>
 *   <li>Input: head = [1, 2, 3, 4, 5]<br>
 *       Output: [1, 5, 2, 4, 3]<br>
 *       Explanation: Split at middle node 3 into [1, 2, 3] and [4, 5], reverse the second half to [5, 4], and interleave (1 -> 5 -> 2 -> 4 -> 3).</li>
 * </ul>
 *
 * <p>Technique practised: Reordering Linked Lists — Find Middle + Reverse Second Half + Alternating Merge
 * (see {@code LinkedList.md}, section "Patterns > Reordering Linked Lists > Reorder List").
 */
public class ReorderList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Reorders the given singly linked list in-place.
     *
     * @param head the head of the singly linked list
     */
    public static void reorderList(ListNode head) {
        // TODO: Find the middle, reverse the second half, and merge the two halves alternately
    }

    public static void main(String[] args) {
        runTest("odd length", buildList(1, 2, 3, 4, 5), List.of(1, 5, 2, 4, 3));
        runTest("even length", buildList(1, 2, 3, 4), List.of(1, 4, 2, 3));
        runTest("two nodes", buildList(1, 2), List.of(1, 2));
        runTest("single node", buildList(1), List.of(1));
    }

    private static void runTest(String name, ListNode head, List<Integer> expected) {
        reorderList(head);
        List<Integer> actual = toList(head);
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
