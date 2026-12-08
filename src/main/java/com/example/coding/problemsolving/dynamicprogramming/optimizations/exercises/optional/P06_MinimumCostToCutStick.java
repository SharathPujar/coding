package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Minimum Cost to Cut a Stick
 *
 * Given a wooden stick of length n units (labeled from 0 to n) and an
 * integer array cuts representing positions where cuts must be made (in any order), each
 * cut incurs a cost equal to the length of the stick segment currently being cut. Return the
 * minimum total cost to perform all cuts.
 *
 * Adding endpoints 0 and n and sorting the cut positions yields an interval DP
 * dp[i][j] = min_{i < k < j} (dp[i][k] + dp[k][j]) + (pos[j] - pos[i]), which satisfies
 * the quadrangle inequality and can be optimized from O(m^3) to O(m^2) using
 * Knuth's optimization.
 *
 * Constraints:
 * - 2 <= n <= 10^6
 * - 0 <= cuts.length <= 100
 * - 1 <= cuts[i] <= n - 1, all values distinct
 *
 * Examples:
 * -
 * Input: n = 7, cuts = [1, 3, 4, 5]
 * Output: 16
 * Explanation: Cutting in order [3, 1, 5, 4] incurs costs 7 on [0, 7] at 3,
 * 3 on [0, 3] at 1, 4 on [3, 7] at 5, and 2 on [3, 5] at 4, totaling 7 + 3 + 4 + 2 = 16.
 *
 * -
 * Input: n = 9, cuts = [5, 6, 1, 4, 2]
 * Output: 22
 * Explanation: Cutting in order [4, 2, 1, 6, 5] incurs costs 9 on [0, 9] at 4,
 * 4 on [0, 4] at 2, 2 on [0, 2] at 1, 5 on [4, 9] at 6, and 2 on [4, 6] at 5,
 * totaling 9 + 4 + 2 + 5 + 2 = 22.
 *
 * Technique practised: Knuth Optimization (Optimizations.md, Section 6).
 */
public class P06_MinimumCostToCutStick {

    /**
     * Returns the minimum total cost to make all specified cuts on a stick of length n.
     *
     * @param n total length of the stick
     * @param cuts positions to cut
     * @return minimum total cutting cost
     */
    public static int minCost(int n, int[] cuts) {
        // TODO: Implement interval DP optimized with Knuth's opt[i][j] monotonicity.
        return 0;
    }

    private static void check(String name, int n, int[] cuts, int expected) {
        int actual = minCost(n, cuts);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example 1", 7, new int[] {1, 3, 4, 5}, 16);
        check("example 2 unsorted cuts", 9, new int[] {5, 6, 1, 4, 2}, 22);
        check("no cuts", 10, new int[] {}, 0);
        check("single cut", 10, new int[] {4}, 10);
        check("two symmetric cuts", 6, new int[] {2, 4}, 10);
    }
}
