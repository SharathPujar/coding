package com.example.coding.datastructures.linkedlist.exercises.must;

/**
 * Problem: Linked List Cycle II (Find Cycle Start)
 *
 * <p>Given the head of a linked list, return the node where the cycle begins. If there is no
 * cycle, return {@code null}. Do not modify the linked list.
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
 *       Output: node with value 2<br>
 *       Explanation: Slow and fast pointers first meet inside the cycle at -4; resetting one pointer to head (3) and advancing both 1 step at a time (3 -> 2 and -4 -> 2) meets at index 1, Node(2).</li>
 *   <li>Input: head = [1] with no cycle<br>
 *       Output: null<br>
 *       Explanation: Node 1 has next == null, so the list terminates immediately with no cycle and returns null.</li>
 * </ul>
 *
 * <p>Technique practised: Cycle Detection — Floyd's Two-Phase Cycle Start Detection
 * (see {@code LinkedList.md}, section "Patterns > Cycle Detection > Find the Starting Node of the Cycle").
 */
public class LinkedListCycleStart {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Finds and returns the node where the cycle begins, or {@code null} if no cycle exists.
     *
     * @param head the head of the singly linked list
     * @return the entry node of the cycle, or {@code null}
     */
    public static ListNode detectCycle(ListNode head) {
        // TODO: Detect meeting point with slow/fast pointers, then reset one pointer to head
        return null;
    }

    public static void main(String[] args) {
        ListNode[] c1 = buildListNodes(3, 2, 0, -4);
        c1[3].next = c1[1];
        runTest("cycle at index 1", c1[0], c1[1]);

        ListNode[] c2 = buildListNodes(1, 2);
        c2[1].next = c2[0];
        runTest("cycle at head", c2[0], c2[0]);

        ListNode[] c3 = buildListNodes(1, 2, 3, 4);
        runTest("no cycle", c3[0], null);

        runTest("empty list", null, null);
    }

    private static void runTest(String name, ListNode head, ListNode expected) {
        ListNode actual = detectCycle(head);
        boolean passed = (actual == expected);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                passed ? "PASS" : "FAIL", name, formatNode(expected), formatNode(actual));
    }

    private static String formatNode(ListNode node) {
        return node == null ? "null" : "Node(" + node.val + ")";
    }

    private static ListNode[] buildListNodes(int... values) {
        ListNode[] nodes = new ListNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        return nodes;
    }
}
