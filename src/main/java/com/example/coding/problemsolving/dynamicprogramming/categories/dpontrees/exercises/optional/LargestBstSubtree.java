package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Largest BST Subtree (LeetCode 333).
 *
 * <p>Given the root of a binary tree, find the largest subtree (which is also a
 * Binary Search Tree) and return its number of nodes. A subtree must include all of
 * its descendants. A tree is a valid BST if every node's left subtree contains only
 * values strictly less than the node's value and its right subtree contains only values
 * strictly greater than the node's value.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 10^4].</li>
 *   <li>-10^4 &lt;= Node.val &lt;= 10^4</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  root = [10, 5, 15, 1, 8, null, 7]
 * Output: 3
 * Explanation: Subtree [5, 1, 8] is a valid BST (1 &lt; 5 &lt; 8) of size 3.
 *              Subtree [15, null, 7] is invalid because right child 7 &lt; 15, which also invalidates the root 10 subtree.
 *
 * Input:  root = [10, 5, 15, 1, 8, 12, 20]
 * Output: 7
 * Explanation: Left subtree [5, 1, 8] (max 8 &lt; 10) and right subtree [15, 12, 20] (min 12 &gt; 10) are both valid BSTs,
 *              so the entire 7-node tree rooted at 10 is a valid BST.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 4 - Subtree summary tuple (validity plus aggregates)
 * (see {@code DPOnTrees.md}, section "Pattern 4: Subtree summary tuple (validity plus aggregates)").</p>
 */
public class LargestBstSubtree {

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

    public static int largestBSTSubtree(TreeNode root) {
        // TODO: Return summary tuple (isBST, minVal, maxVal, size) bottom-up and track the largest valid BST size.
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
        int actual = largestBSTSubtree(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Example 1", buildTree(10, 5, 15, 1, 8, null, 7), 3);
        runTest("Whole tree is BST", buildTree(10, 5, 15, 1, 8, 12, 20), 7);
        runTest("Inverted children", buildTree(5, 10, 2), 1);
        runTest("Duplicate blocks parent", buildTree(5, 5, 6), 1);
        runTest("Single node", buildTree(1), 1);
        runTest("Empty tree", null, 0);
    }
}
