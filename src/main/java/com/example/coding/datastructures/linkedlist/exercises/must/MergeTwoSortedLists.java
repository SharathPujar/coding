package com.example.coding.datastructures.linkedlist.exercises.must;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Merge Two Sorted Lists
 *
 * <p>You are given the heads of two sorted linked lists {@code list1} and {@code list2}.
 * Merge the two lists into one sorted list by splicing together the nodes of the first two lists,
 * and return the head of the merged linked list.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes in both lists is in the range [0, 50]</li>
 *   <li>-100 <= Node.val <= 100</li>
 *   <li>Both {@code list1} and {@code list2} are sorted in non-decreasing order</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: list1 = [1, 2, 4], list2 = [1, 3, 4]<br>
 *       Output: [1, 1, 2, 3, 4, 4]<br>
 *       Explanation: Compare current heads and append the smaller node each step: 1 (list1), 1 (list2), 2 (list1), 3 (list2), 4 (list1), and finally the remaining 4 (list2).</li>
 *   <li>Input: list1 = [], list2 = [0]<br>
 *       Output: [0]<br>
 *       Explanation: list1 is empty (null), so the remaining non-empty list2 ([0]) is attached directly as the merged list.</li>
 * </ul>
 *
 * <p>Technique practised: Merging and Splitting — Two-Pointer Merge with Dummy Node
 * (see {@code LinkedList.md}, section "Patterns > Merging and Splitting > Merge Two Sorted Linked Lists").
 */
public class MergeTwoSortedLists {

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
     * Merges two sorted singly linked lists into a single sorted list.
     *
     * @param list1 the head of the first sorted list
     * @param list2 the head of the second sorted list
     * @return the head of the merged sorted list
     */
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // TODO: Use a dummy node and compare heads of list1 and list2 iteratively
        return null;
    }

    public static void main(String[] args) {
        runTest("interleaved lists", buildList(1, 2, 4), buildList(1, 3, 4), List.of(1, 1, 2, 3, 4, 4));
        runTest("both empty", null, null, List.of());
        runTest("one empty", null, buildList(0), List.of(0));
        runTest("disjoint ranges", buildList(1, 2, 3), buildList(4, 5, 6), List.of(1, 2, 3, 4, 5, 6));
    }

    private static void runTest(String name, ListNode l1, ListNode l2, List<Integer> expected) {
        List<Integer> actual = toList(mergeTwoLists(l1, l2));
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
