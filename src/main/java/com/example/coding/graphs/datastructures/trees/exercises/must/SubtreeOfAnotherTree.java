package com.example.coding.graphs.datastructures.trees.exercises.must;

/**
 * Given the roots of two binary trees {@code root} and {@code subRoot}, return {@code true} if
 * there is a subtree of {@code root} with the same structure and node values of {@code subRoot},
 * and {@code false} otherwise.
 *
 * <p>A subtree of a binary tree is a tree consisting of a node in the tree and all of its
 * descendants.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes in {@code root} is in the range [0, 2000].</li>
 *   <li>Number of nodes in {@code subRoot} is in the range [1, 1000].</li>
 *   <li>-10^4 &lt;= Node.val &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: root = [3, 4, 5, 1, 2], subRoot = [4, 1, 2]<br>
 *       Output: true<br>
 *       Explanation: The subtree rooted at node 4 in root has children 1 and 2 (both leaves),
 *       matching subRoot [4, 1, 2] identically in values and structure.</li>
 *   <li>Input: root = [3, 4, 5, 1, 2, null, null, null, null, 0], subRoot = [4, 1, 2]<br>
 *       Output: false<br>
 *       Explanation: Node 4 in root has descendant 0 under node 2, whereas node 2 in subRoot is a
 *       leaf; since a subtree must include all descendants, no exact match exists.</li>
 * </ul>
 *
 * <p>Technique: Structural Tree Comparison Recursion (extending Same Tree check across candidate
 * subtree roots), from Trees.md section "Common problems".
 */
public class SubtreeOfAnotherTree {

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

    public static boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // TODO: Implement subtree check using a same-tree structural comparison helper.
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL")
                + " [" + name + "] expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        // 1. Empty root with non-empty subRoot
        check("empty root", false, isSubtree(null, new TreeNode(1)));

        // 2. Identical single-node trees
        check("single node match", true, isSubtree(new TreeNode(1), new TreeNode(1)));

        // 3. Duplicate root value where child matches
        TreeNode dupRoot = new TreeNode(1, new TreeNode(1), null);
        check("duplicate value match", true, isSubtree(dupRoot, new TreeNode(1)));

        // 4. Classic positive case
        TreeNode root4 = new TreeNode(3,
                new TreeNode(4, new TreeNode(1), new TreeNode(2)),
                new TreeNode(5));
        TreeNode sub4 = new TreeNode(4, new TreeNode(1), new TreeNode(2));
        check("classic match", true, isSubtree(root4, sub4));

        // 5. Extra descendant under node 2 breaks exact subtree match
        TreeNode root5 = new TreeNode(3,
                new TreeNode(4, new TreeNode(1), new TreeNode(2, new TreeNode(0), null)),
                new TreeNode(5));
        check("extra descendant mismatch", false, isSubtree(root5, sub4));
    }
}
