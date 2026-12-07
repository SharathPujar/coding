package com.example.coding.graphs.datastructures.trees.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Given the {@code root} of a binary tree, return the values of its boundary in anti-clockwise
 * direction starting from the root.
 *
 * <p>The boundary consists of (without duplicates):
 * <ol>
 *   <li>The root (if the tree is non-empty).</li>
 *   <li>The left boundary (top-down from {@code root.left}, preferring {@code left} else
 *       {@code right}), excluding leaf nodes; empty if {@code root.left == null}.</li>
 *   <li>All leaf nodes from left to right (excluding the root if it is a single-node tree).</li>
 *   <li>The right boundary (bottom-up from {@code root.right}, preferring {@code right} else
 *       {@code left}), excluding leaf nodes; empty if {@code root.right == null}.</li>
 * </ol>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes in the tree is in the range [0, 10^4].</li>
 *   <li>-1000 &lt;= Node.val &lt;= 1000</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: root = [1, null, 2, 3, 4]<br>
 *       Output: [1, 3, 4, 2]<br>
 *       Explanation: Root is 1; left boundary is empty since root.left is null; leaves
 *       left-to-right are [3, 4]; bottom-up right boundary (excluding leaf 4) is [2].</li>
 *   <li>Input: root = [1, 2, 3, 4, 5, 6, null, null, null, 7, 8, 9, 10]<br>
 *       Output: [1, 2, 4, 7, 8, 9, 10, 6, 3]<br>
 *       Explanation: Root is 1, left boundary (excluding leaf 4) is [2], leaves left-to-right
 *       are [4, 7, 8, 9, 10], and bottom-up right boundary (3 -&gt; 6, excluding leaf 10) is [6, 3].</li>
 * </ul>
 *
 * <p>Technique: Boundary Traversal Anticlockwise (root + left boundary + leaves + reverse right
 * boundary), from Trees.md section "Side Views of Binary Tree".
 */
public class BoundaryOfBinaryTree {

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

    public static List<Integer> boundaryOfBinaryTree(TreeNode root) {
        // TODO: Implement anticlockwise boundary traversal (left boundary, leaves, right boundary).
        return new ArrayList<>();
    }

    private static void check(String name, List<Integer> expected, List<Integer> actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL")
                + " [" + name + "] expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        // 1. Empty tree
        check("empty", List.of(), boundaryOfBinaryTree(null));

        // 2. Single node
        check("single node", List.of(1), boundaryOfBinaryTree(new TreeNode(1)));

        // 3. No left subtree
        TreeNode noLeft = new TreeNode(1,
                null,
                new TreeNode(2, new TreeNode(3), new TreeNode(4)));
        check("no left subtree", List.of(1, 3, 4, 2), boundaryOfBinaryTree(noLeft));

        // 4. Full example with inner zig-zag right boundary (3 -> 6)
        TreeNode full = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4),
                        new TreeNode(5, new TreeNode(7), new TreeNode(8))),
                new TreeNode(3,
                        new TreeNode(6, new TreeNode(9), new TreeNode(10)),
                        null));
        check("full tree",
                List.of(1, 2, 4, 7, 8, 9, 10, 6, 3),
                boundaryOfBinaryTree(full));

        // 5. Left-skewed tree
        TreeNode leftSkewed = new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null);
        check("left skewed", List.of(1, 2, 3), boundaryOfBinaryTree(leftSkewed));
    }
}
