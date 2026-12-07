package com.example.coding.graphs.datastructures.trees.exercises.optional;

/**
 * Given the {@code root} of a binary tree, return the leftmost value in the last row of the tree.
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes in the tree is in the range [1, 10^4].</li>
 *   <li>-2^31 &lt;= Node.val &lt;= 2^31 - 1</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: root = [2, 1, 3]<br>
 *       Output: 1<br>
 *       Explanation: The last row (depth 1) contains nodes [1, 3], and its leftmost value is 1.</li>
 *   <li>Input: root = [1, 2, 3, 4, null, 5, 6, null, null, 7]<br>
 *       Output: 7<br>
 *       Explanation: Level-by-level rows are [1], [2, 3], [4, 5, 6], and [7]; the last row
 *       (depth 3) consists of node 7 (left child of 5), so the leftmost value is 7.</li>
 * </ul>
 *
 * <p>Technique: Left Side View using Level Order BFS (last element of the left view) or
 * level-tracking DFS, from Trees.md section "Side Views of Binary Tree".
 */
public class FindBottomLeftTreeValue {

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

    public static int findBottomLeftValue(TreeNode root) {
        // TODO: Implement bottom-left tree value using left side view (BFS or DFS with depth).
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL")
                + " [" + name + "] expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        // 1. Single node
        check("single node", 1, findBottomLeftValue(new TreeNode(1)));

        // 2. Simple 2-level tree
        TreeNode t2 = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        check("two levels", 1, findBottomLeftValue(t2));

        // 3. Deepest leftmost node is under the right subtree
        TreeNode t3 = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), null),
                new TreeNode(3, new TreeNode(5, new TreeNode(7), null), new TreeNode(6)));
        check("deepest in right subtree", 7, findBottomLeftValue(t3));

        // 4. Right-skewed tree
        TreeNode rightSkewed = new TreeNode(1, null, new TreeNode(2, null, new TreeNode(3)));
        check("right skewed", 3, findBottomLeftValue(rightSkewed));

        // 5. Left node has only a right child at bottom level
        TreeNode t5 = new TreeNode(1,
                new TreeNode(2, null, new TreeNode(4)),
                new TreeNode(3));
        check("right child of left node", 4, findBottomLeftValue(t5));
    }
}
