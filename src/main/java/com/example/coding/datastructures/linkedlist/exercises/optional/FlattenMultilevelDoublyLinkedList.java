package com.example.coding.datastructures.linkedlist.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Flatten a Multilevel Doubly Linked List
 *
 * <p>You are given a doubly linked list where each node has {@code prev}, {@code next}, and an
 * optional {@code child} pointer pointing to a separate doubly linked list. Flatten the list so
 * that all nodes appear in a single-level doubly linked list (depth-first order: child list is
 * spliced in right after its parent node and before {@code parent.next}). Set all {@code child}
 * pointers to {@code null}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes does not exceed 1000</li>
 *   <li>1 <= Node.val <= 10^5</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: 1-2-3-4-5-6 with child 7-8-9-10 on 3, and child 11-12 on 8<br>
 *       Output: [1, 2, 3, 7, 8, 11, 12, 9, 10, 4, 5, 6]<br>
 *       Explanation: Following 1 -> 2 -> 3, splice 3's child (7 -> 8 -> ...) before 4; at 8, splice its child (11 -> 12) before 9 -> 10, then continue after 10 to 4 -> 5 -> 6 with all child pointers set to null.</li>
 *   <li>Input: null<br>
 *       Output: []<br>
 *       Explanation: An empty list has no nodes to traverse or splice, so flattening returns null ([]).</li>
 * </ul>
 *
 * <p>Technique practised: Flattening Linked Lists — Depth-First Stack / Recursive Splicing
 * (see {@code LinkedList.md}, section "Patterns > Flattening Linked Lists > Flatten a Multilevel Doubly Linked List").
 */
public class FlattenMultilevelDoublyLinkedList {

    public static class Node {
        public int val;
        public Node prev;
        public Node next;
        public Node child;

        public Node(int val) {
            this.val = val;
        }
    }

    /**
     * Flattens a multilevel doubly linked list into a single-level doubly linked list.
     *
     * @param head the head of the multilevel doubly linked list
     * @return the head of the flattened doubly linked list
     */
    public static Node flatten(Node head) {
        // TODO: Traverse nodes; when child != null, splice child list between current and current.next
        return null;
    }

    public static void main(String[] args) {
        Node level1 = linkDoubly(1, 2, 3, 4, 5, 6);
        Node level2 = linkDoubly(7, 8, 9, 10);
        Node level3 = linkDoubly(11, 12);
        nodeAt(level1, 2).child = level2;
        nodeAt(level2, 1).child = level3;
        runTest("three-level list", level1, List.of(1, 2, 3, 7, 8, 11, 12, 9, 10, 4, 5, 6));

        Node singleChild = linkDoubly(1);
        singleChild.child = linkDoubly(2);
        singleChild.child.child = linkDoubly(3);
        runTest("vertical child chain", singleChild, List.of(1, 2, 3));

        runTest("flat list", linkDoubly(1, 2, 3), List.of(1, 2, 3));
        runTest("empty list", null, List.of());
    }

    private static void runTest(String name, Node head, List<Integer> expected) {
        Node result = flatten(head);
        List<Integer> actual = toListAndVerifyLinks(result);
        boolean passed = Objects.equals(expected, actual);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                passed ? "PASS" : "FAIL", name, expected, actual);
    }

    private static Node linkDoubly(int... values) {
        Node head = null;
        Node prev = null;
        for (int v : values) {
            Node node = new Node(v);
            if (head == null) {
                head = node;
            } else {
                prev.next = node;
                node.prev = prev;
            }
            prev = node;
        }
        return head;
    }

    private static Node nodeAt(Node head, int index) {
        Node curr = head;
        for (int i = 0; i < index && curr != null; i++) {
            curr = curr.next;
        }
        return curr;
    }

    private static List<Integer> toListAndVerifyLinks(Node head) {
        List<Integer> result = new ArrayList<>();
        Node curr = head;
        Node prev = null;
        int guard = 0;
        while (curr != null && guard++ < 1000) {
            if (curr.prev != prev || curr.child != null) {
                // Indicate structural invariant failure in output
                result.add(-999999);
                return result;
            }
            result.add(curr.val);
            prev = curr;
            curr = curr.next;
        }
        return result;
    }
}
