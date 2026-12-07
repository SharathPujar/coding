package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Binary Tree Cameras (LeetCode 968).
 *
 * <p>You are given the root of a binary tree. You install cameras on the tree nodes
 * where each camera at a node can monitor its parent, itself, and its immediate children.
 * Return the minimum number of cameras needed to monitor all nodes of the tree.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 1000].</li>
 *   <li>Node.val == 0</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  root = [0, 0, null, 0, 0]
 * Output: 1
 * Explanation: The tree has 4 nodes: root, root.left, and root.left's two leaf children.
 *              Placing 1 camera on root.left monitors itself, its parent (root), and both children, covering all nodes.
 *
 * Input:  root = [0, 0, null, 0, null, 0, null, null, 0]
 * Output: 2
 * Explanation: This is a 5-node chain (root -> left -> left -> left -> right); one camera on a path covers at most 3 nodes.
 *              Placing cameras at the 2nd node (covering nodes 1-3) and 4th node (covering nodes 3-5) monitors all 5 nodes.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 3 - Node status as state (covered, direction, ...)
 * (see {@code DPOnTrees.md}, section "Pattern 3: Node status as state (covered, direction, ...)").</p>
 */
public class BinaryTreeCameras {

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

    public static int minCameraCover(TreeNode root) {
        // TODO: Track three states per node: {hasCamera, coveredByChild, needsParentCover}.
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
        int actual = minCameraCover(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Example 1", buildTree(0, 0, null, 0, 0), 1);
        runTest("Example 2 (chain of 5)", buildTree(0, 0, null, 0, null, 0, null, null, 0), 2);
        runTest("Single node", buildTree(0), 1);
        runTest("Empty tree", null, 0);
        runTest("Three nodes", buildTree(0, 0, 0), 1);
        runTest("Perfect tree of 7 nodes", buildTree(0, 0, 0, 0, 0, 0, 0), 2);
    }
}
