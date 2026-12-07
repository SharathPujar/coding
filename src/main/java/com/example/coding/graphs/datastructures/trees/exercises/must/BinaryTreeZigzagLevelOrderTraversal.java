package com.example.coding.graphs.datastructures.trees.exercises.must;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Given the root of a binary tree, return the zigzag level order traversal of its nodes' values
 * (i.e., from left to right, then right to left for the next level, and alternate between).
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes in the tree is in the range [0, 2000].</li>
 *   <li>-100 &lt;= Node.val &lt;= 100</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: root = [3, 9, 20, null, null, 15, 7]<br>
 *       Output: [[3], [20, 9], [15, 7]]<br>
 *       Explanation: Level 0 is traversed left-to-right ([3]), level 1 right-to-left ([20, 9]),
 *       and level 2 left-to-right ([15, 7]).</li>
 *   <li>Input: root = [1]<br>
 *       Output: [[1]]<br>
 *       Explanation: Only level 0 exists with the single root node 1, giving [[1]].</li>
 * </ul>
 *
 * <p>Technique: Level Order Traversal / ZigZag Level Order (BFS with level-by-level queue
 * processing and alternating direction), from Trees.md section "Traversal".
 */
public class BinaryTreeZigzagLevelOrderTraversal {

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

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        // TODO: Implement zigzag level order traversal using BFS.
        return new ArrayList<>();
    }

    private static void check(String name, List<List<Integer>> expected, List<List<Integer>> actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL")
                + " [" + name + "] expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        // 1. Empty tree
        check("empty", List.of(), zigzagLevelOrder(null));

        // 2. Single node
        check("single node", List.of(List.of(1)), zigzagLevelOrder(new TreeNode(1)));

        // 3. Balanced 3-level tree
        TreeNode t3 = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        check("balanced",
                List.of(List.of(3), List.of(20, 9), List.of(15, 7)),
                zigzagLevelOrder(t3));

        // 4. 4-level tree
        TreeNode t4 = new TreeNode(1,
                new TreeNode(2, new TreeNode(4, new TreeNode(6), new TreeNode(7)), null),
                new TreeNode(3, null, new TreeNode(5)));
        check("four levels",
                List.of(List.of(1), List.of(3, 2), List.of(4, 5), List.of(7, 6)),
                zigzagLevelOrder(t4));

        // 5. Left-skewed tree
        TreeNode skewed = new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null);
        check("left skewed",
                Arrays.asList(List.of(1), List.of(2), List.of(3)),
                zigzagLevelOrder(skewed));
    }
}
