package com.example.coding.datastructures.arrays.twopointers.exercises.optional;

/**
 * Linked List Cycle II.
 *
 * <p>Given the {@code head} of a singly linked list, return the node where the cycle begins.
 * If there is no cycle, return {@code null}. Do not modify the linked list.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range {@code [0, 10^4]}</li>
 *   <li>{@code -10^5 <= Node.val <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:       head = [3, 2, 0, -4] with tail connected to index 1
 * Output:      node with val 2
 * Explanation: Nodes link as 3 (idx 0) -> 2 (idx 1) -> 0 (idx 2) -> -4 (idx 3) -> 2 (idx 1),
 *              so the cycle starts at the node at index 1 (val 2).
 *
 * Input:       head = [1] with no cycle
 * Output:      null
 * Explanation: The single node has next == null, so the list terminates with no cycle.
 * </pre>
 *
 * <p>Technique practised: Slow &amp; Fast Pointers — Two Pointers on Linked Lists (Floyd's Cycle Detection)
 * (see {@code TwoPointers.md}).
 */
public class LinkedListCycleII {

    /**
     * Singly linked list node definition.
     */
    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Finds the entry node of the cycle in a linked list, or {@code null} if no cycle exists.
     *
     * @param head the head of the linked list
     * @return the node where the cycle begins, or {@code null} if acyclic
     */
    public static ListNode detectCycle(ListNode head) {
        // TODO: Detect meeting point with slow/fast pointers, then reset one pointer to head to find cycle start.
        return null;
    }

    private static ListNode[] buildList(int[] values, int cycleIndex) {
        if (values.length == 0) {
            return new ListNode[]{null, null};
        }
        ListNode[] nodes = new ListNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        ListNode cycleEntry = null;
        if (cycleIndex >= 0 && cycleIndex < values.length) {
            cycleEntry = nodes[cycleIndex];
            nodes[values.length - 1].next = cycleEntry;
        }
        return new ListNode[]{nodes[0], cycleEntry};
    }

    private static String describeNode(ListNode node) {
        return node == null ? "null" : "ListNode(" + node.val + ")";
    }

    private static void runTest(String name, int[] values, int cycleIndex) {
        ListNode[] built = buildList(values, cycleIndex);
        ListNode head = built[0];
        ListNode expected = built[1];
        ListNode actual = detectCycle(head);
        boolean passed = (expected == actual);
        System.out.printf("[%s] %s | expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL", name, describeNode(expected), describeNode(actual));
    }

    public static void main(String[] args) {
        runTest("Cycle at index 1", new int[]{3, 2, 0, -4}, 1);
        runTest("Cycle at head (index 0)", new int[]{1, 2}, 0);
        runTest("Single node without cycle", new int[]{1}, -1);
        runTest("Single node self-cycle", new int[]{1}, 0);
        runTest("Empty list", new int[]{}, -1);
        runTest("Multi-node acyclic list", new int[]{1, 2, 3, 4}, -1);
    }
}
