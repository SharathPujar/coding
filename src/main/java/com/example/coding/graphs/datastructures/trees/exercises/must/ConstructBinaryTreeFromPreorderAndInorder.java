package com.example.coding.graphs.datastructures.trees.exercises.must;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Given two integer arrays {@code preorder} and {@code inorder} where {@code preorder} is the
 * preorder traversal of a binary tree and {@code inorder} is the inorder traversal of the same
 * tree, construct and return the binary tree.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= preorder.length &lt;= 3000</li>
 *   <li>inorder.length == preorder.length</li>
 *   <li>All values in {@code preorder} and {@code inorder} are unique.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: preorder = [3, 9, 20, 15, 7], inorder = [9, 3, 15, 20, 7]<br>
 *       Output: [3, 9, 20, null, null, 15, 7]<br>
 *       Explanation: preorder[0] = 3 is the root and splits inorder at index 1 into left [9] and
 *       right [15, 20, 7]; recursively, 20 splits [15, 20, 7] into left leaf 15 and right leaf 7.</li>
 *   <li>Input: preorder = [-1], inorder = [-1]<br>
 *       Output: [-1]<br>
 *       Explanation: preorder[0] = -1 is the root with empty left and right partitions in inorder,
 *       producing a single-node tree [-1].</li>
 * </ul>
 *
 * <p>Technique: Preorder and Inorder DFS Traversal (using preorder roots to partition inorder
 * subtrees recursively), from Trees.md section "Traversal".
 */
public class ConstructBinaryTreeFromPreorderAndInorder {

    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode() {}

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        // TODO: Implement binary tree reconstruction from preorder and inorder traversals.
        return null;
    }

    private static boolean isSameTree(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null || a.val != b.val) {
            return false;
        }
        return isSameTree(a.left, b.left) && isSameTree(a.right, b.right);
    }

    private static String serialize(TreeNode root) {
        if (root == null) {
            return "[]";
        }
        List<String> out = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            if (curr == null) {
                out.add("null");
            } else {
                out.add(String.valueOf(curr.val));
                q.add(curr.left);
                q.add(curr.right);
            }
        }
        while (!out.isEmpty() && "null".equals(out.get(out.size() - 1))) {
            out.remove(out.size() - 1);
        }
        return out.toString();
    }

    private static void check(String name, TreeNode expected, TreeNode actual) {
        boolean pass = isSameTree(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL")
                + " [" + name + "] expected=" + serialize(expected)
                + ", actual=" + serialize(actual));
    }

    public static void main(String[] args) {
        // 1. Empty arrays
        check("empty", null, buildTree(new int[] {}, new int[] {}));

        // 2. Single node
        check("single node", new TreeNode(-1), buildTree(new int[] {-1}, new int[] {-1}));

        // 3. Classic balanced example
        TreeNode expected3 = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        check("classic",
                expected3,
                buildTree(new int[] {3, 9, 20, 15, 7}, new int[] {9, 3, 15, 20, 7}));

        // 4. Left-skewed tree
        TreeNode leftSkewed = new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null);
        check("left skewed",
                leftSkewed,
                buildTree(new int[] {1, 2, 3}, new int[] {3, 2, 1}));

        // 5. Right-skewed tree
        TreeNode rightSkewed = new TreeNode(1, null, new TreeNode(2, null, new TreeNode(3)));
        check("right skewed",
                rightSkewed,
                buildTree(new int[] {1, 2, 3}, new int[] {1, 2, 3}));
    }
}
