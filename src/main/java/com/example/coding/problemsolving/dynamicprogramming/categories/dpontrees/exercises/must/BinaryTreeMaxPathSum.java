package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.must;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Binary Tree Maximum Path Sum (LeetCode 124).
 *
 * <p>A path in a binary tree is a sequence of nodes where each pair of adjacent nodes
 * has an edge connecting them. A node can appear at most once in the path, and the path
 * does not need to pass through the root. The path sum is the sum of the node values
 * in the path. Given the root of a non-empty binary tree, return the maximum path sum
 * of any non-empty path.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [1, 3 * 10^4].</li>
 *   <li>-1000 &lt;= Node.val &lt;= 1000</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  root = [1, 2, 3]
 * Output: 6
 * Explanation: The optimal path goes from left child 2 through root 1 to right child 3 (2 -> 1 -> 3), giving 2 + 1 + 3 = 6.
 *
 * Input:  root = [-10, 9, 20, null, null, 15, 7]
 * Output: 42
 * Explanation: The optimal path is 15 -> 20 -> 7 with sum 15 + 20 + 7 = 42.
 *              Extending upward through root -10 to reach 9 adds -10 + 9 = -1, lowering the sum to 34.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 1 - Return one value, collect the answer at every node
 * (see {@code DPOnTrees.md}, section "Pattern 1: Return one value, collect the answer at every node").</p>
 */
public class BinaryTreeMaxPathSum {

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

    public static int maxPathSum(TreeNode root) {
        // TODO: Return best downward path starting at each node (clamped at 0 for children) and update global max with bent path.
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
        int actual = maxPathSum(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("All positive small", buildTree(1, 2, 3), 6);
        runTest("Path skipping negative root", buildTree(-10, 9, 20, null, null, 15, 7), 42);
        runTest("Single negative node", buildTree(-3), -3);
        runTest("Positive root with negative child", buildTree(2, -1), 2);
        runTest("All negative nodes", buildTree(-2, -1, -3), -1);
        runTest("Deep tree through root", buildTree(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1), 48);
    }
}
