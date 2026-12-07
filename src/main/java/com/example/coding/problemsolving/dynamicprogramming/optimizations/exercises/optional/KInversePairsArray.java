package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * K Inverse Pairs Array
 *
 * <p>For an integer array {@code nums}, an inverse pair is a pair of indices {@code (i, j)} such
 * that {@code 0 <= i < j < nums.length} and {@code nums[i] > nums[j]}. Given two integers
 * {@code n} and {@code k}, return the number of distinct permutations of {@code {1, 2, ..., n}}
 * that contain exactly {@code k} inverse pairs, modulo {@code 1_000_000_007}.
 *
 * <p>The naive recurrence {@code dp[i][j] = sum_{p=0}^{min(j, i - 1)} dp[i - 1][j - p]} takes
 * {@code O(n * k^2)}, which can be reduced to {@code O(n * k)} using prefix sums over the previous
 * DP row.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 1000}</li>
 *   <li>{@code 0 <= k <= 1000}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code n = 3, k = 0}<br>
 *     Output: {@code 1}<br>
 *     Explanation: Only the strictly increasing permutation {@code [1, 2, 3]} has 0 inverse pairs.
 *   </li>
 *   <li>
 *     Input: {@code n = 3, k = 1}<br>
 *     Output: {@code 2}<br>
 *     Explanation: Among all 6 permutations of {@code {1, 2, 3}}, only {@code [1, 3, 2]} (pair (3, 2))
 *     and {@code [2, 1, 3]} (pair (2, 1)) have exactly 1 inverse pair.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Dynamic Programming with Suffix/Prefix Optimization</b> (Optimizations.md, Section 12).
 */
public class KInversePairsArray {

    /**
     * Returns the count of permutations of {@code 1..n} having exactly {@code k} inverse pairs,
     * modulo {@code 1_000_000_007}.
     *
     * @param n number of elements
     * @param k exact number of inverse pairs
     * @return count modulo {@code 1_000_000_007}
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
