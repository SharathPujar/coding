package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.must;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * House Robber III (LeetCode 337).
 *
 * <p>A thief has found a new place for his thievery arranged like a binary tree.
 * Every house has one parent house except the root. Security systems will automatically
 * contact the police if two directly-linked houses are broken into on the same night.
 * Given the root of the binary tree, return the maximum amount of money the thief
 * can rob without alerting the police.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>Number of nodes is in the range [0, 10^4].</li>
 *   <li>0 &lt;= Node.val &lt;= 10^4</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  root = [3, 2, 3, null, 3, null, 1]
 * Output: 7
 * Explanation: Robbing root (3) skips its children (2 and 3) and allows robbing both grandchildren (3 and 1) for 3 + 3 + 1 = 7.
 *              Skipping root yields at most max(2, 3) + max(3, 1) = 3 + 3 = 6.
 *
 * Input:  root = [3, 4, 5, 1, 3, null, 1]
 * Output: 9
 * Explanation: Skipping root (3) and robbing its two children (4 and 5) gives 4 + 5 = 9.
 *              Robbing root (3) with grandchildren (1, 3, 1) yields only 3 + 1 + 3 + 1 = 8.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 2 - Take or skip (flag = is this node chosen)
 * (see {@code DPOnTrees.md}, section "Pattern 2: Take or skip (flag = is this node chosen)").</p>
 */
public class HouseRobberIII {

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

    public static int rob(TreeNode root) {
        // TODO: Return {robThisNode, skipThisNode} from each subtree in post-order.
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
        int actual = rob(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Example 1", buildTree(3, 2, 3, null, 3, null, 1), 7);
        runTest("Example 2", buildTree(3, 4, 5, 1, 3, null, 1), 9);
        runTest("Skip two consecutive levels", buildTree(4, 1, null, 2, null, 3), 7);
        runTest("Single node", buildTree(5), 5);
        runTest("Empty tree", null, 0);
    }
}
