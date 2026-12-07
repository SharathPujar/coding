package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Longest ZigZag Path in a Binary Tree (LeetCode 1372).
 *
 * <p>A ZigZag path for a binary tree is defined as choosing any node and a direction
 * (right or left), moving to the child in that direction, then alternating directions
 * (right -&gt; left -&gt; right ...) until you cannot move further. Zigzag length is
 * defined as the number of nodes visited minus 1 (i.e., the number of edges).
 * Return the longest ZigZag path contained in the given tree.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 5 * 10^4].</li>
 *   <li>1 &lt;= Node.val &lt;= 100</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  root = [1, null, 1, 1, 1, null, null, 1, 1, null, 1, null, null, null, 1]
 * Output: 3
 * Explanation: Starting at root.right, alternating right -> left -> right visits 4 nodes along 3 edges
 *              (the last node only has a right child, so it cannot turn left again).
 *
 * Input:  root = [1, 1, 1, null, 1, null, null, 1, 1, null, 1]
 * Output: 4
 * Explanation: Starting at the root, the path left -> right -> left -> right visits 5 nodes across 4 edges.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 3 - Node status as state (covered, direction, ...)
 * (see {@code DPOnTrees.md}, section "Pattern 3: Node status as state (covered, direction, ...)").</p>
 */
public class LongestZigZagPath {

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

    public static int longestZigZag(TreeNode root) {
        // TODO: Track {longestStartingLeft, longestStartingRight} at each node and update the global maximum.
        return 0;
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

    private static void runTest(String name, TreeNode root, int expected) {
        int actual = longestZigZag(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Example 1", buildTree(1, null, 1, 1, 1, null, null, 1, 1, null, 1, null, null, null, 1), 3);
        runTest("Example 2", buildTree(1, 1, 1, null, 1, null, null, 1, 1, null, 1), 4);
        runTest("Single node", buildTree(1), 0);
        runTest("Empty tree", null, 0);
        runTest("Straight left chain", buildTree(1, 1, null, 1, null, 1), 1);
    }
}
