package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Insertion Sort List
 *
 * <p>Given the head of a singly linked list, sort the list using insertion sort, and return the
 * sorted list's head. At each step, take one node from the input list and insert it into its
 * correct sorted position in the growing sorted prefix.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [1, 5000]</li>
 *   <li>-5000 <= Node.val <= 5000</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [4, 2, 1, 3]<br>
 *       Output: [1, 2, 3, 4]<br>
 *       Explanation: Insert each node into the sorted prefix in order: [4] -> [2, 4] -> [1, 2, 4] -> [1, 2, 3, 4].</li>
 *   <li>Input: head = [-1, 5, 3, 4, 0]<br>
 *       Output: [-1, 0, 3, 4, 5]<br>
 *       Explanation: The sorted prefix grows step by step: [-1] -> [-1, 5] -> [-1, 3, 5] -> [-1, 3, 4, 5] -> [-1, 0, 3, 4, 5].</li>
 * </ul>
 *
 * <p>Technique practised: Sorting Linked Lists — Pointer-Based Insertion Sort
 * (see {@code LinkedList.md}, section "Patterns > Sorting Linked Lists > Insertion Sort Linked List").
 */
public class InsertionSortList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Sorts a singly linked list in ascending order using insertion sort.
     *
     * @param head the head of the unsorted linked list
     * @return the head of the sorted linked list
     */
    public static ListNode insertionSortList(ListNode head) {
        // TODO: Maintain a sorted dummy-headed list and insert each node in sorted position
        return null;
    }

    public static void main(String[] args) {
        runTest("four elements", buildList(4, 2, 1, 3), List.of(1, 2, 3, 4));
        runTest("mixed negatives", buildList(-1, 5, 3, 4, 0), List.of(-1, 0, 3, 4, 5));
        runTest("reverse sorted", buildList(5, 4, 3, 2, 1), List.of(1, 2, 3, 4, 5));
        runTest("duplicates", buildList(3, 1, 2, 1, 3), List.of(1, 1, 2, 3, 3));
        runTest("single node", buildList(10), List.of(10));
    }

    private static void runTest(String name, ListNode head, List<Integer> expected) {
        List<Integer> actual = toList(insertionSortList(head));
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
