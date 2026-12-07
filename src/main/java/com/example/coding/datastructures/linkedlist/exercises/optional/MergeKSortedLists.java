package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Merge k Sorted Lists
 *
 * <p>You are given an array of {@code k} linked-lists {@code lists}, where each linked-list is
 * sorted in ascending order. Merge all the linked-lists into one sorted linked-list and return it.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 <= k <= 10^4</li>
 *   <li>0 <= lists[i].length <= 500</li>
 *   <li>-10^4 <= lists[i][j] <= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: lists = [[1, 4, 5], [1, 3, 4], [2, 6]]<br>
 *       Output: [1, 1, 2, 3, 4, 4, 5, 6]<br>
 *       Explanation: Repeatedly pop the smallest active list head: from {1, 1, 2} take 1, then {4, 1, 2} take 1, then {4, 3, 2} take 2, followed by 3, 4, 4, 5, and 6.</li>
 *   <li>Input: lists = []<br>
 *       Output: []<br>
 *       Explanation: With k = 0 input lists, there are no nodes to merge, so the result is empty ([]).</li>
 * </ul>
 *
 * <p>Technique practised: Merging and Splitting — Min-Heap (PriorityQueue) Multi-Way Merge
 * (see {@code LinkedList.md}, section "Patterns > Merging and Splitting > Merge k Sorted Linked Lists").
 */
public class MergeKSortedLists {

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
     * Merges an array of sorted linked lists into a single sorted linked list.
     *
     * @param lists array of heads of sorted linked lists
     * @return the head of the merged sorted list
     */
    public static ListNode mergeKLists(ListNode[] lists) {
        // TODO: Use a PriorityQueue (min-heap) keyed by node value or divide-and-conquer merge
        return null;
    }

    public static void main(String[] args) {
        runTest("three sorted lists",
                new ListNode[]{buildList(1, 4, 5), buildList(1, 3, 4), buildList(2, 6)},
                List.of(1, 1, 2, 3, 4, 4, 5, 6));
        runTest("empty array", new ListNode[]{}, List.of());
        runTest("array with null lists", new ListNode[]{null, buildList(1, 3), null, buildList(2)}, List.of(1, 2, 3));
        runTest("single list", new ListNode[]{buildList(-5, 0, 5)}, List.of(-5, 0, 5));
    }

    private static void runTest(String name, ListNode[] lists, List<Integer> expected) {
        List<Integer> actual = toList(mergeKLists(lists));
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
