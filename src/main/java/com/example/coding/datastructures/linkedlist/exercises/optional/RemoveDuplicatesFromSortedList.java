package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Remove Duplicates from Sorted List
 *
 * <p>Given the head of a sorted singly linked list, delete all duplicates such that each element
 * appears only once. Return the linked list sorted as well.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 300]</li>
 *   <li>-100 <= Node.val <= 100</li>
 *   <li>The list is guaranteed to be sorted in ascending order</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [1, 1, 2]<br>
 *       Output: [1, 2]<br>
 *       Explanation: At the first 1, the next node also has value 1, so the duplicate is unlinked (1 -> 2), leaving [1, 2].</li>
 *   <li>Input: head = [1, 1, 2, 3, 3]<br>
 *       Output: [1, 2, 3]<br>
 *       Explanation: Consecutive duplicates are skipped in place—the second 1 (index 1) and the second 3 (index 4)—leaving unique sorted values [1, 2, 3].</li>
 * </ul>
 *
 * <p>Technique practised: Basic Operations — Sequential Traversal and In-Place Node Deletion
 * (see {@code LinkedList.md}, section "Patterns > Basic Operations > Traversal/Insertion/Deletion/Searching").
 */
public class RemoveDuplicatesFromSortedList {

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
     * Removes duplicate values from a sorted singly linked list.
     *
     * @param head the head of the sorted linked list
     * @return the head of the deduplicated linked list
     */
    public static ListNode deleteDuplicates(ListNode head) {
        // TODO: Traverse the sorted list and unlink consecutive nodes with equal values
        return null;
    }

    public static void main(String[] args) {
        runTest("leading duplicate", buildList(1, 1, 2), List.of(1, 2));
        runTest("multiple duplicates", buildList(1, 1, 2, 3, 3), List.of(1, 2, 3));
        runTest("all duplicates", buildList(5, 5, 5, 5), List.of(5));
        runTest("empty list", null, List.of());
        runTest("already unique", buildList(1, 2, 3, 4), List.of(1, 2, 3, 4));
    }

    private static void runTest(String name, ListNode head, List<Integer> expected) {
        List<Integer> actual = toList(deleteDuplicates(head));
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
