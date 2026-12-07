package com.example.coding.graphs.datastructures.trees.exercises.must;

/**
 * Given the {@code root} of a binary tree, return the length of the diameter of the tree.
 * The diameter of a binary tree is the length of the longest path between any two nodes in a
 * tree, measured by the number of edges between them. This path may or may not pass through the
 * root.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes in the tree is in the range [0, 10^4].</li>
 *   <li>-100 &lt;= Node.val &lt;= 100</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: root = [1, 2, 3, 4, 5]<br>
 *       Output: 3<br>
 *       Explanation: The longest path is [4, 2, 1, 3] (or [5, 2, 1, 3]), passing through root 1
 *       (left subtree height 2 + right subtree height 1) with 3 edges.</li>
 *   <li>Input: root = [1, 2]<br>
 *       Output: 1<br>
 *       Explanation: The only path between two nodes connects 1 and 2 via 1 edge.</li>
 * </ul>
 *
 * <p>Technique: Bottom-up O(N) Depth/Height Recursion (computing subtree heights while updating
 * the global best diameter), from Trees.md section "Common problems".
 */
public class DiameterOfBinaryTree {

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

    public static int diameterOfBinaryTree(TreeNode root) {
        // TODO: Implement O(N) bottom-up height recursion to compute tree diameter.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL")
                + " [" + name + "] expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        // 1. Empty tree
        check("empty", 0, diameterOfBinaryTree(null));

        // 2. Single node
        check("single node", 0, diameterOfBinaryTree(new TreeNode(1)));

        // 3. Two nodes
        check("two nodes", 1, diameterOfBinaryTree(new TreeNode(1, new TreeNode(2), null)));

        // 4. Classic through root
        TreeNode classic = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3));
        check("classic", 3, diameterOfBinaryTree(classic));

        // 5. Longest path does not pass through root (5 -> 3 -> 2 -> 4 -> 6 has 4 edges)
        TreeNode subLeft = new TreeNode(3, new TreeNode(5), null);
        TreeNode subRight = new TreeNode(4, null, new TreeNode(6));
        TreeNode offRoot = new TreeNode(1, new TreeNode(2, subLeft, subRight), null);
        check("off-root diameter", 4, diameterOfBinaryTree(offRoot));
    }
}
