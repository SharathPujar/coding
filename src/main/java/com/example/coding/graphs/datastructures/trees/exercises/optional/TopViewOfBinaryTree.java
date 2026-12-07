package com.example.coding.graphs.datastructures.trees.exercises.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Given the {@code root} of a binary tree, return the top view of the binary tree from left to
 * right. A node is visible from the top if it is the topmost node at its horizontal distance
 * {@code hd} from the root (where root has {@code hd = 0}, {@code left} has {@code hd - 1}, and
 * {@code right} has {@code hd + 1}). If two nodes share the same horizontal distance and depth,
 * the leftmost node in level order is chosen.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes in the tree is in the range [0, 10^4].</li>
 *   <li>-10^5 &lt;= Node.val &lt;= 10^5</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: root = [1, 2, 3, 4, 5, 6, 7]<br>
 *       Output: [4, 2, 1, 3, 7]<br>
 *       Explanation: Topmost nodes by horizontal distance are hd=-2 (4), hd=-1 (2), hd=0 (1,
 *       hiding 5 and 6 below it), hd=1 (3), and hd=2 (7), yielding [4, 2, 1, 3, 7].</li>
 *   <li>Input: root = [1]<br>
 *       Output: [1]<br>
 *       Explanation: Only root node 1 exists at hd=0, so the top view is [1].</li>
 * </ul>
 *
 * <p>Technique: Horizontal Distance (HD) with Level Order BFS / Depth-Tracked DFS and
 * {@code TreeMap}, from Trees.md section "Side Views of Binary Tree".
 */
public class TopViewOfBinaryTree {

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

    public static List<Integer> topView(TreeNode root) {
        // TODO: Implement top view using horizontal distance tracking and a TreeMap.
        return new ArrayList<>();
    }

    private static void check(String name, List<Integer> expected, List<Integer> actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL")
                + " [" + name + "] expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        // 1. Empty tree
        check("empty", List.of(), topView(null));

        // 2. Single node
        check("single node", List.of(1), topView(new TreeNode(1)));

        // 3. Complete 3-level tree
        TreeNode complete = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, new TreeNode(6), new TreeNode(7)));
        check("complete tree", List.of(4, 2, 1, 3, 7), topView(complete));

        // 4. Deeper left-subtree branch extends past right subtree (hd=2 is node 6 at depth 4)
        TreeNode deepBranch = new TreeNode(1,
                new TreeNode(2,
                        null,
                        new TreeNode(4,
                                null,
                                new TreeNode(5, null, new TreeNode(6)))),
                new TreeNode(3));
        check("deep branch visible on right", List.of(2, 1, 3, 6), topView(deepBranch));

        // 5. Left-skewed tree
        TreeNode leftSkewed = new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null);
        check("left skewed", List.of(3, 2, 1), topView(leftSkewed));
    }
}
