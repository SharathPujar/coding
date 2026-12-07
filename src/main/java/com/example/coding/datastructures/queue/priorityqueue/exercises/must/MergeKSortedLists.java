package com.example.coding.datastructures.queue.priorityqueue.exercises.must;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Merge k Sorted Lists.
 *
 * <p>You are given an array of {@code k} linked-lists {@code lists}, where each linked-list is
 * sorted in ascending order. Merge all the linked-lists into one sorted linked-list and return its
 * head.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= lists.length &lt;= 10^4</li>
 *   <li>0 &lt;= length of each list &lt;= 500</li>
 *   <li>-10^4 &lt;= Node.val &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: lists = [[1, 4, 5], [1, 3, 4], [2, 6]]
 * Output: [1, 1, 2, 3, 4, 4, 5, 6]
 * Explanation: Merging the three sorted lists 1->4->5, 1->3->4, and 2->6 in non-decreasing
 * order pulls nodes 1, 1, 2, 3, 4, 4, 5, 6.
 *
 * Input: lists = []
 * Output: []
 * Explanation: There are no input lists to merge, so the merged list is empty.
 * </pre>
 *
 * <p>Technique: Merge K sorted (PriorityQueue.md &rarr; Patterns &rarr; Merge K sorted) using a
 * min-heap of list head nodes.
 */
public class MergeKSortedLists {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode() {
        }

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        // TODO: Insert non-null heads into a min-heap ordered by val, poll smallest, and push its next.
        return null;
    }

    private static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    private static int[] toArray(ListNode head) {
        List<Integer> values = new ArrayList<>();
        ListNode curr = head;
        while (curr != null) {
            values.add(curr.val);
            curr = curr.next;
        }
        int[] result = new int[values.size()];
        for (int i = 0; i < values.size(); i++) {
            result[i] = values.get(i);
        }
        return result;
    }

    private static void verify(String name, int[][] rawLists, int[] expected) {
        ListNode[] lists = new ListNode[rawLists.length];
        for (int i = 0; i < rawLists.length; i++) {
            lists[i] = buildList(rawLists[i]);
        }
        int[] actual = toArray(mergeKLists(lists));
        String status = Arrays.equals(actual, expected) ? "PASS" : "FAIL";
        System.out.printf(
                "[%s] %s | expected=%s, actual=%s%n",
                status, name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        verify(
                "standard 3 lists",
                new int[][]{{1, 4, 5}, {1, 3, 4}, {2, 6}},
                new int[]{1, 1, 2, 3, 4, 4, 5, 6});
        verify("empty outer array", new int[][]{}, new int[]{});
        verify("single empty list", new int[][]{{}}, new int[]{});
        verify(
                "mixed empty lists and negatives",
                new int[][]{{}, {-3, -1, 2}, {}, {-2, 0}},
                new int[]{-3, -2, -1, 0, 2});
        verify("single node", new int[][]{{5}}, new int[]{5});
    }
}
