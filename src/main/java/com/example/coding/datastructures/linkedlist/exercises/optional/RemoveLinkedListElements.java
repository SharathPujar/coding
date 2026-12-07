package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Remove Linked List Elements
 *
 * <p>Given the head of a singly linked list and an integer {@code val}, remove all the nodes of
 * the linked list that have {@code node.val == val}, and return the new head.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 10^4]</li>
 *   <li>1 <= Node.val <= 50</li>
 *   <li>0 <= val <= 50</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [1, 2, 6, 3, 4, 5, 6], val = 6<br>
 *       Output: [1, 2, 3, 4, 5]<br>
 *       Explanation: Nodes with value 6 at indices 2 and 6 are bypassed (2 -> 3 and 5 -> null), leaving [1, 2, 3, 4, 5].</li>
 *   <li>Input: head = [7, 7, 7, 7], val = 7<br>
 *       Output: []<br>
 *       Explanation: All four nodes match val = 7 and are skipped starting from the dummy head, returning an empty list ([]).</li>
 * </ul>
 *
 * <p>Technique practised: Basic Operations — Traversal and Deletion with a Dummy Head
 * (see {@code LinkedList.md}, section "Patterns > Basic Operations > Traversal/Insertion/Deletion/Searching").
 */
public class RemoveLinkedListElements {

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
     * Removes all nodes with value equal to {@code val} from the linked list.
     *
     * @param head the head of the singly linked list
     * @param val  the target value to remove
     * @return the head of the modified linked list
     */
    public static ListNode removeElements(ListNode head, int val) {
        // TODO: Traverse the list using a dummy head and skip nodes matching val
        return null;
    }

    public static void main(String[] args) {
        runTest("remove middle and tail", buildList(1, 2, 6, 3, 4, 5, 6), 6, List.of(1, 2, 3, 4, 5));
        runTest("empty list", null, 1, List.of());
        runTest("all nodes match", buildList(7, 7, 7, 7), 7, List.of());
        runTest("remove head only", buildList(1, 2, 3), 1, List.of(2, 3));
        runTest("no nodes match", buildList(1, 2, 3), 9, List.of(1, 2, 3));
    }

    private static void runTest(String name, ListNode head, int val, List<Integer> expected) {
        List<Integer> actual = toList(removeElements(head, val));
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
