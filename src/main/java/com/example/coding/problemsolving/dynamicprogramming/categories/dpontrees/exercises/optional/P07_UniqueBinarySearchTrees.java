package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

/**
 * Unique Binary Search Trees (LeetCode 96).
 *
 * Given an integer n, return the number of structurally unique BSTs
 * (binary search trees) which have exactly n nodes of unique values
 * from 1 to n.
 *
 * Constraints:
 * - 0 <= n <= 19
 *
 * Examples:
 * Input:  n = 3
 * Output: 5
 * Explanation: Choosing each value in [1..3] as root: root 1 gives G(0)*G(2) = 2, root 2 gives G(1)*G(1) = 1,
 * and root 3 gives G(2)*G(0) = 2, for a total of 2 + 1 + 2 = 5 structurally unique BSTs.
 *
 * Input:  n = 1
 * Output: 1
 * Explanation: With a single node (value 1), there is only 1 possible BST structure (just the root).
 *
 * Technique: Pattern 5 - Counting by tree shape
 * (see DPOnTrees.md, section "Pattern 5: Counting by tree shape").
 */
public class P07_UniqueBinarySearchTrees {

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
