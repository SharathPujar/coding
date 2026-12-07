package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Sort List (Merge Sort on Linked List)
 *
 * <p>Given the head of a linked list, return the list after sorting it in ascending order.
 * Aim for O(n log n) time complexity and O(log n) or O(1) space complexity.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 5 * 10^4]</li>
 *   <li>-10^5 <= Node.val <= 10^5</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [4, 2, 1, 3]<br>
 *       Output: [1, 2, 3, 4]<br>
 *       Explanation: Split into [4, 2] and [1, 3], recursively sort each half to [2, 4] and [1, 3], and merge them in ascending order into [1, 2, 3, 4].</li>
 *   <li>Input: head = [-1, 5, 3, 4, 0]<br>
 *       Output: [-1, 0, 3, 4, 5]<br>
 *       Explanation: Split around the midpoint (e.g. [-1, 5] and [3, 4, 0]), sort both halves to [-1, 5] and [0, 3, 4], and merge them into [-1, 0, 3, 4, 5].</li>
 * </ul>
 *
 * <p>Technique practised: Sorting Linked Lists — Divide-and-Conquer Merge Sort
 * (see {@code LinkedList.md}, section "Patterns > Sorting Linked Lists > Merge Sort Linked List").
 */
public class SortLinkedList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Sorts a singly linked list in ascending order using Merge Sort.
     *
     * @param head the head of the unsorted linked list
     * @return the head of the sorted linked list
     */
    public static ListNode sortList(ListNode head) {
        // TODO: Split the list at the midpoint, recursively sort both halves, and merge them
        return null;
    }

    public static void main(String[] args) {
        runTest("four elements", buildList(4, 2, 1, 3), List.of(1, 2, 3, 4));
        runTest("negatives and duplicates", buildList(-1, 5, 3, 4, 0, 3), List.of(-1, 0, 3, 3, 4, 5));
        runTest("already sorted", buildList(1, 2, 3), List.of(1, 2, 3));
        runTest("single node", buildList(7), List.of(7));
        runTest("empty list", null, List.of());
    }

    private static void runTest(String name, ListNode head, List<Integer> expected) {
        List<Integer> actual = toList(sortList(head));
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
