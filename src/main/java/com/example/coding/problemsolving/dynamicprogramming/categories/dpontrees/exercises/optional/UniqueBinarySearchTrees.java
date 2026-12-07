package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

/**
 * Unique Binary Search Trees (LeetCode 96).
 *
 * <p>Given an integer {@code n}, return the number of structurally unique BSTs
 * (binary search trees) which have exactly {@code n} nodes of unique values
 * from {@code 1} to {@code n}.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= n &lt;= 19</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 3
 * Output: 5
 * Explanation: Choosing each value in [1..3] as root: root 1 gives G(0)*G(2) = 2, root 2 gives G(1)*G(1) = 1,
 *              and root 3 gives G(2)*G(0) = 2, for a total of 2 + 1 + 2 = 5 structurally unique BSTs.
 *
 * Input:  n = 1
 * Output: 1
 * Explanation: With a single node (value 1), there is only 1 possible BST structure (just the root).
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 5 - Counting by tree shape
 * (see {@code DPOnTrees.md}, section "Pattern 5: Counting by tree shape").</p>
 */
public class UniqueBinarySearchTrees {

    public static int numTrees(int n) {
        // TODO: Compute G(n) = sum_{i=1..n} G(i - 1) * G(n - i) with G(0) = G(1) = 1.
        return 0;
    }

    private static void runTest(String name, int n, int expected) {
        int actual = numTrees(n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("n = 0", 0, 1);
        runTest("n = 1", 1, 1);
        runTest("n = 2", 2, 2);
        runTest("n = 3", 3, 5);
        runTest("n = 4", 4, 14);
        runTest("n = 5", 5, 42);
        runTest("n = 19 (max 32-bit int Catalan)", 19, 1767263190);
    }
}
