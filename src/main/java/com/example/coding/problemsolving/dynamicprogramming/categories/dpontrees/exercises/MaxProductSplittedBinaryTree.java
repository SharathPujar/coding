package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Maximum Product of Splitted Binary Tree (LeetCode 1339).
 *
 * <p>Given the root of a binary tree, split the binary tree into two subtrees by
 * removing one edge such that the product of the sums of the subtrees is maximized.
 * Return the maximum product of the sums of the two subtrees. Since the answer may
 * be too large, return it modulo {@code 10^9 + 7}. Note that you need to maximize
 * the answer before taking the mod, not after taking it.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [2, 5 * 10^4].</li>
 *   <li>1 &lt;= Node.val &lt;= 10^5</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  root = [1, 2, 3, 4, 5, 6]
 * Output: 110  (remove edge above 2: sums 11 and 10 -> 110)
 *
 * Input:  root = [1, null, 2, 3, 4, null, null, 5, 6]
 * Output: 90   (remove edge above 4: sums 15 and 6 -> 90)
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 6 - Subtree sums and rerooting
 * (see {@code DPOnTrees.md}, section "Pattern 6: Subtree sums and rerooting").</p>
 */
public class MaxProductSplittedBinaryTree {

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

    public static int maxProduct(TreeNode root) {
        // TODO: Compute total sum T, then maximize S(v) * (T - S(v)) over all nodes using long before taking mod 1e9+7.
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
        int actual = maxProduct(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Example 1", buildTree(1, 2, 3, 4, 5, 6), 110);
        runTest("Example 2", buildTree(1, null, 2, 3, 4, null, null, 5, 6), 90);
        runTest("Two nodes", buildTree(1, 1), 1);
        runTest("Overflow needs long", buildTree(50000, 50000), 499999986);
        runTest("Maximize before mod", buildTree(31623, 31623, 1), 45745);
    }
}
