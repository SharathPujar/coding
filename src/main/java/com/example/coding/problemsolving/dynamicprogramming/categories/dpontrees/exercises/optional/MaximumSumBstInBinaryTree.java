package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Maximum Sum BST in Binary Tree (LeetCode 1373).
 *
 * <p>Given a binary tree {@code root}, return the maximum sum of all keys of any
 * subtree which is also a Binary Search Tree (BST). A subtree is a BST if every
 * node in its left subtree has a key strictly less than the node's key, every node
 * in its right subtree has a key strictly greater than the node's key, and both
 * left and right subtrees are also BSTs. An empty subtree is a valid BST with sum 0.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 4 * 10^4].</li>
 *   <li>-4 * 10^4 &lt;= Node.val &lt;= 4 * 10^4</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  root = [1, 4, 3, 2, 4, 2, 5, null, null, null, null, null, null, 4, 6]
 * Output: 20
 * Explanation: Subtree rooted at 3 (nodes 3, 2, 5, 4, 6) is a valid BST with sum 3 + 2 + 5 + 4 + 6 = 20.
 *              Left subtree at 4 is invalid since its right child equals 4, and root 1 fails BST ordering.
 *
 * Input:  root = [-4, -2, -5]
 * Output: 0
 * Explanation: Only the leaf subtrees [-2] and [-5] are valid BSTs (root -4 is invalid since -2 &gt; -4 and -5 &lt; -4).
 *              Because both have negative sums and an empty subtree is a valid BST with sum 0, the maximum sum is 0.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 4 - Subtree summary tuple (validity plus aggregates)
 * (see {@code DPOnTrees.md}, section "Pattern 4: Subtree summary tuple (validity plus aggregates)").</p>
 */
public class MaximumSumBstInBinaryTree {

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

    public static int maxSumBST(TreeNode root) {
        // TODO: Return summary tuple (isBST, minVal, maxVal, sum) bottom-up and track the max sum >= 0.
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
        int actual = maxSumBST(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Example 1", buildTree(1, 4, 3, 2, 4, 2, 5, null, null, null, null, null, null, 4, 6), 20);
        runTest("Example 2 (duplicate blocks BST)", buildTree(4, 3, null, 1, 2), 2);
        runTest("All negative values", buildTree(-4, -2, -5), 0);
        runTest("Whole tree is valid BST", buildTree(2, 1, 3), 6);
        runTest("Empty tree", null, 0);
    }
}
