package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Reverse Nodes in k-Group
 *
 * <p>Given the head of a linked list, reverse the nodes of the list {@code k} at a time,
 * and return the modified list. {@code k} is a positive integer and is less than or equal to the
 * length of the linked list. If the number of nodes is not a multiple of {@code k}, the remaining
 * nodes at the end should stay in their original order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes n is in the range [1, 5000]</li>
 *   <li>0 <= Node.val <= 1000</li>
 *   <li>1 <= k <= n</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [1, 2, 3, 4, 5], k = 2<br>
 *       Output: [2, 1, 4, 3, 5]<br>
 *       Explanation: Reverse each full 2-node group ([1, 2] -> [2, 1] and [3, 4] -> [4, 3]); the trailing [5] has fewer than 2 nodes, so it stays unchanged.</li>
 *   <li>Input: head = [1, 2, 3, 4, 5], k = 3<br>
 *       Output: [3, 2, 1, 4, 5]<br>
 *       Explanation: Reverse the first 3-node group [1, 2, 3] -> [3, 2, 1]; the remaining [4, 5] has only 2 nodes (less than k = 3), so it stays in original order.</li>
 * </ul>
 *
 * <p>Technique practised: Reversal Problems — Group-Wise Sublist Reversal with Dummy Node
 * (see {@code LinkedList.md}, section "Patterns > Reversal Problems > Reverse Nodes in k-Group").
 */
public class ReverseNodesInKGroup {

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
     * Reverses nodes of the linked list in groups of size {@code k}.
     *
     * @param head the head of the singly linked list
     * @param k    the group size
     * @return the head of the modified linked list
     */
    public static ListNode reverseKGroup(ListNode head, int k) {
        // TODO: Check remaining group size >= k, reverse k nodes, and reconnect group boundaries
        return null;
    }

    public static void main(String[] args) {
        runTest("k=2 with remainder", buildList(1, 2, 3, 4, 5), 2, List.of(2, 1, 4, 3, 5));
        runTest("k=3 with remainder", buildList(1, 2, 3, 4, 5), 3, List.of(3, 2, 1, 4, 5));
        runTest("k=1 no change", buildList(1, 2, 3), 1, List.of(1, 2, 3));
        runTest("exact multiple", buildList(1, 2, 3, 4), 2, List.of(2, 1, 4, 3));
        runTest("k equals length", buildList(1, 2, 3), 3, List.of(3, 2, 1));
    }

    private static void runTest(String name, ListNode head, int k, List<Integer> expected) {
        List<Integer> actual = toList(reverseKGroup(head, k));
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
