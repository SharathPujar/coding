package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Diameter of Binary Tree (LeetCode 543).
 *
 * <p>Given the root of a binary tree, return the length of the diameter of the tree.
 * The diameter of a binary tree is the length (number of edges) of the longest path
 * between any two nodes in a tree. This path may or may not pass through the root.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 10^4].</li>
 *   <li>-100 &lt;= Node.val &lt;= 100</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  root = [1, 2, 3, 4, 5]
 * Output: 3
 * Explanation: The longest path is [4, 2, 1, 3] (or [5, 2, 1, 3]), spanning 3 edges:
 *              2 edges in root 1's left subtree plus 1 edge in its right subtree.
 *
 * Input:  root = [1, 2]
 * Output: 1
 * Explanation: The tree has two nodes connected by a single edge [2, 1], so the diameter is 1 edge.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 1 - Return one value, collect the answer at every node
 * (see {@code DPOnTrees.md}, section "Pattern 1: Return one value, collect the answer at every node").</p>
 */
public class DiameterOfBinaryTree {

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

    public static int diameterOfBinaryTree(TreeNode root) {
        // TODO: Compute subtree height bottom-up and track the max (leftHeight + rightHeight + 2) across all nodes.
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
        int actual = diameterOfBinaryTree(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Standard tree", buildTree(1, 2, 3, 4, 5), 3);
        runTest("Two nodes", buildTree(1, 2), 1);
        runTest("Single node", buildTree(1), 0);
        runTest("Empty tree", null, 0);
        runTest("Diameter not through root", buildTree(1, 2, null, 3, 4, 5, null, null, 6), 4);
        runTest("Left-skewed chain", buildTree(1, 2, null, 3, null, 4), 3);
    }
}
