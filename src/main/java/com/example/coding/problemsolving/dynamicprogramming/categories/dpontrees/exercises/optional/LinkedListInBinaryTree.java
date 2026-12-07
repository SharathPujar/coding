package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Linked List in Binary Tree (LeetCode 1367).
 *
 * <p>Given a binary tree {@code root} and a linked list with {@code head} as the first node,
 * return {@code true} if all the elements in the linked list starting from {@code head}
 * correspond to some downward path connected in the binary tree, and {@code false} otherwise.
 * A downward path means a path that starts at some node and goes downwards (parent to child).</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes in the tree is in the range [0, 2500].</li>
 *   <li>Number of nodes in the list is in the range [1, 100].</li>
 *   <li>1 &lt;= Node.val &lt;= 100</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  head = [4, 2, 8], root = [1, 4, 4, null, 2, 2, null, 1, null, 6, 8, null, null, null, null, 1, 3]
 * Output: true
 * Explanation: Starting at root.right (4), the downward path 4 -> 2 (left) -> 8 (right) matches [4, 2, 8].
 *
 * Input:  head = [1, 4, 2, 6, 8], root = [1, 4, 4, null, 2, 2, null, 1, null, 6, 8, null, null, null, null, 1, 3]
 * Output: false
 * Explanation: On the right branch (1 -> 4 -> 2), nodes 6 and 8 are sibling children of 2, so no single downward path visits both 6 and 8.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 7 - Extra dimension in the state (count or position)
 * (see {@code DPOnTrees.md}, section "Pattern 7: Extra dimension in the state (count or position)").</p>
 */
public class LinkedListInBinaryTree {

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

    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static boolean isSubPath(ListNode head, TreeNode root) {
        // TODO: Check M(v, head) for every tree node v, or apply KMP automaton DP along root-to-leaf paths.
        return false;
    }

    private static ListNode buildList(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : vals) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }

    private static TreeNode buildTree(Integer... vals) {
        if (vals == null || vals.length == 0 || vals[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(vals[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int idx = 1;
        while (!queue.isEmpty() && idx < vals.length) {
            TreeNode cur = queue.poll();
            if (idx < vals.length) {
                if (vals[idx] != null) {
                    cur.left = new TreeNode(vals[idx]);
                    queue.offer(cur.left);
                }
                idx++;
            }
            if (idx < vals.length) {
                if (vals[idx] != null) {
                    cur.right = new TreeNode(vals[idx]);
                    queue.offer(cur.right);
                }
                idx++;
            }
        }
        return root;
    }

    private static void runTest(String name, ListNode head, TreeNode root, boolean expected) {
        boolean actual = isSubPath(head, root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        TreeNode sampleTree = buildTree(1, 4, 4, null, 2, 2, null, 1, null, 6, 8, null, null, null, null, 1, 3);
        runTest("Example 1 (subpath starting mid-tree)", buildList(4, 2, 8), sampleTree, true);
        runTest("Example 2 (starts at root)", buildList(1, 4, 2, 6), sampleTree, true);
        runTest("Example 3 (list too long)", buildList(1, 4, 2, 6, 8), sampleTree, false);
        runTest("Restart match on overlapping prefix",
                buildList(1, 1, 2), buildTree(1, 1, null, 1, null, 2), true);
        runTest("Single node match", buildList(5), buildTree(1, 2, 5), true);
        runTest("Single node miss", buildList(5), buildTree(1, 2, 3), false);
        runTest("Empty tree", buildList(1), null, false);
    }
}
