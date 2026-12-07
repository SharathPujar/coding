package com.example.coding.datastructures.linkedlist.exercises.must;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Problem: Remove Nth Node From End of List
 *
 * <p>Given the head of a linked list, remove the {@code n}-th node from the end of the list and
 * return its head. Solve this in one pass.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes sz is in the range [1, 30]</li>
 *   <li>0 <= Node.val <= 100</li>
 *   <li>1 <= n <= sz</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: head = [1, 2, 3, 4, 5], n = 2<br>
 *       Output: [1, 2, 3, 5]<br>
 *       Explanation: Counting from the tail (5 is 1st, 4 is 2nd), the 2nd node from the end is 4; linking 3 -> 5 removes 4 and yields [1, 2, 3, 5].</li>
 *   <li>Input: head = [1], n = 1<br>
 *       Output: []<br>
 *       Explanation: In a 1-node list, the 1st node from the end is the sole node 1; unlinking it from the dummy head leaves [].</li>
 * </ul>
 *
 * <p>Technique practised: Deletion Problems — Fixed-Gap Two Pointers with Dummy Head
 * (see {@code LinkedList.md}, section "Patterns > Deletion Problems > Remove Nth Node from End").
 */
public class RemoveNthNodeFromEnd {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Removes the {@code n}-th node from the end of the list and returns the updated head.
     *
     * @param head the head of the singly linked list
     * @param n    1-based position from the end to remove
     * @return the head of the modified linked list
     */
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        // TODO: Advance fast pointer n+1 steps from dummy, then move both pointers until fast == null
        return null;
    }

    public static void main(String[] args) {
        runTest("remove 2nd from end", buildList(1, 2, 3, 4, 5), 2, List.of(1, 2, 3, 5));
        runTest("single node n=1", buildList(1), 1, List.of());
        runTest("remove tail n=1", buildList(1, 2), 1, List.of(1));
        runTest("remove head n=length", buildList(1, 2, 3), 3, List.of(2, 3));
    }

    private static void runTest(String name, ListNode head, int n, List<Integer> expected) {
        List<Integer> actual = toList(removeNthFromEnd(head, n));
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
