package com.example.coding.datastructures.linkedlist.exercises.optional;

/**
 * Problem: Linked List Cycle
 *
 * <p>Given {@code head}, the head of a linked list, determine if the linked list has a cycle in it.
 * A cycle exists if some node in the list can be reached again by continuously following the
 * {@code next} pointer.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 10^4]</li>
 *   <li>-10^5 <= Node.val <= 10^5</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [3, 2, 0, -4] with tail connected to index 1<br>
 *       Output: true<br>
 *       Explanation: Node -4 (index 3) links back to node 2 (index 1), forming the cycle 2 -> 0 -> -4 -> 2; slow (1 step) and fast (2 steps) pointers meet at -4 after 3 steps.</li>
 *   <li>Input: head = [1, 2] with no cycle<br>
 *       Output: false<br>
 *       Explanation: Following next goes 1 -> 2 -> null; the fast pointer reaches null without looping back, so no cycle exists.</li>
 * </ul>
 *
 * <p>Technique practised: Cycle Detection — Floyd's Tortoise and Hare (Fast &amp; Slow Pointers)
 * (see {@code LinkedList.md}, section "Patterns > Cycle Detection > Detect a Cycle in a Linked List").
 */
public class LinkedListCycle {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Determines whether the given singly linked list contains a cycle.
     *
     * @param head the head of the singly linked list
     * @return {@code true} if there is a cycle, {@code false} otherwise
     */
    public static boolean hasCycle(ListNode head) {
        // TODO: Advance slow by 1 step and fast by 2 steps to detect a cycle
        return false;
    }

    public static void main(String[] args) {
        runTest("cycle to index 1", buildCyclicList(new int[]{3, 2, 0, -4}, 1), true);
        runTest("cycle to head", buildCyclicList(new int[]{1, 2}, 0), true);
        runTest("self loop single node", buildCyclicList(new int[]{1}, 0), true);
        runTest("no cycle multiple nodes", buildCyclicList(new int[]{1, 2, 3, 4}, -1), false);
        runTest("single node no cycle", buildCyclicList(new int[]{1}, -1), false);
        runTest("empty list", null, false);
    }

    private static void runTest(String name, ListNode head, boolean expected) {
        boolean actual = hasCycle(head);
        boolean passed = (expected == actual);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                passed ? "PASS" : "FAIL", name, expected, actual);
    }

    private static ListNode buildCyclicList(int[] values, int pos) {
        if (values.length == 0) {
            return null;
        }
        ListNode[] nodes = new ListNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        if (pos >= 0 && pos < values.length) {
            nodes[values.length - 1].next = nodes[pos];
        }
        return nodes[0];
    }
}
