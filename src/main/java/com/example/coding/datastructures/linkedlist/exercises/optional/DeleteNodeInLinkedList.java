package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Delete Node in a Linked List
 *
 * <p>There is a singly-linked list {@code head} and you are given a node {@code node} to be
 * deleted. You are NOT given access to the {@code head} of the list. All values in the linked
 * list are unique, and {@code node} is guaranteed not to be the last node in the list.
 * Delete the given node such that the number of nodes decreases by one and all other values
 * remain in the same relative order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [2, 1000]</li>
 *   <li>-1000 <= Node.val <= 1000</li>
 *   <li>{@code node} is not the tail node of the list</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [4, 5, 1, 9], node = Node(5)<br>
 *       Output: [4, 1, 9]<br>
 *       Explanation: Copy the next node's value (1) into Node(5) and link past the old Node(1) to Node(9), leaving [4, 1, 9].</li>
 *   <li>Input: head = [4, 5, 1, 9], node = Node(1)<br>
 *       Output: [4, 5, 9]<br>
 *       Explanation: Copy the next node's value (9) into Node(1) and set its next pointer to null (skipping the old tail), leaving [4, 5, 9].</li>
 * </ul>
 *
 * <p>Technique practised: Deletion Problems — Overwrite-and-Bypass Deletion Without Head Access
 * (see {@code LinkedList.md}, section "Patterns > Deletion Problems > Delete Node in a Linked List").
 */
public class DeleteNodeInLinkedList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Deletes the given non-tail node from its singly linked list without access to the head.
     *
     * @param node the node to delete (guaranteed non-null and not the tail)
     */
    public static void deleteNode(ListNode node) {
        // TODO: Copy next node's value into node and skip over node.next
    }

    public static void main(String[] args) {
        ListNode[] n1 = buildNodes(4, 5, 1, 9);
        runTest("delete second node (5)", n1[0], n1[1], List.of(4, 1, 9));

        ListNode[] n2 = buildNodes(4, 5, 1, 9);
        runTest("delete third node (1)", n2[0], n2[2], List.of(4, 5, 9));

        ListNode[] n3 = buildNodes(1, 2);
        runTest("delete head of two-node list", n3[0], n3[0], List.of(2));
    }

    private static void runTest(String name, ListNode head, ListNode target, List<Integer> expected) {
        deleteNode(target);
        List<Integer> actual = toList(head);
        boolean passed = Objects.equals(expected, actual);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                passed ? "PASS" : "FAIL", name, expected, actual);
    }

    private static ListNode[] buildNodes(int... values) {
        ListNode[] nodes = new ListNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        return nodes;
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
