package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * K Inverse Pairs Array
 *
 * For an integer array nums, an inverse pair is a pair of indices (i, j) such
 * that 0 <= i < j < nums.length and nums[i] > nums[j]. Given two integers
 * n and k, return the number of distinct permutations of {1, 2, ..., n}
 * that contain exactly k inverse pairs, modulo 1_000_000_007.
 *
 * The naive recurrence dp[i][j] = sum_{p=0}^{min(j, i - 1)} dp[i - 1][j - p] takes
 * O(n * k^2), which can be reduced to O(n * k) using prefix sums over the previous
 * DP row.
 *
 * Constraints:
 * - 1 <= n <= 1000
 * - 0 <= k <= 1000
 *
 * Examples:
 * -
 * Input: n = 3, k = 0
 * Output: 1
 * Explanation: Only the strictly increasing permutation [1, 2, 3] has 0 inverse pairs.
 *
 * -
 * Input: n = 3, k = 1
 * Output: 2
 * Explanation: Among all 6 permutations of {1, 2, 3}, only [1, 3, 2] (pair (3, 2))
 * and [2, 1, 3] (pair (2, 1)) have exactly 1 inverse pair.
 *
 * Technique practised: Dynamic Programming with Suffix/Prefix Optimization (Optimizations.md, Section 12).
 */
public class P12_KInversePairsArray {

    /**
     * Returns the count of permutations of 1..n having exactly k inverse pairs,
     * modulo 1_000_000_007.
     *
     * @param n number of elements
     * @param k exact number of inverse pairs
     * @return count modulo 1_000_000_007
     */
    public static int kInversePairs(int n, int k) {
        // TODO: Implement O(n * k) DP using prefix sums over the previous row.
        return 0;
    }

    private static void check(String name, int n, int k, int expected) {
        int actual = kInversePairs(n, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("n=1 k=0", 1, 0, 1);
        check("n=1 k=1", 1, 1, 0);
        check("n=3 k=0", 3, 0, 1);
        check("n=3 k=1", 3, 1, 2);
        check("n=3 k=2", 3, 2, 2);
        check("n=3 k=4 impossible", 3, 4, 0);
        check("n=4 k=2", 4, 2, 5);
        check("n=4 k=3", 4, 3, 6);
    }
}
