package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Minimum Cost to Cut a Stick
 *
 * <p>Given a wooden stick of length {@code n} units (labeled from {@code 0} to {@code n}) and an
 * integer array {@code cuts} representing positions where cuts must be made (in any order), each
 * cut incurs a cost equal to the length of the stick segment currently being cut. Return the
 * minimum total cost to perform all cuts.
 *
 * <p>Adding endpoints {@code 0} and {@code n} and sorting the cut positions yields an interval DP
 * {@code dp[i][j] = min_{i < k < j} (dp[i][k] + dp[k][j]) + (pos[j] - pos[i])}, which satisfies
 * the quadrangle inequality and can be optimized from {@code O(m^3)} to {@code O(m^2)} using
 * Knuth's optimization.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 2 <= n <= 10^6}</li>
 *   <li>{@code 0 <= cuts.length <= 100}</li>
 *   <li>{@code 1 <= cuts[i] <= n - 1}, all values distinct</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code n = 7, cuts = [1, 3, 4, 5]}<br>
 *     Output: {@code 16}<br>
 *     Explanation: Cutting in order {@code [3, 1, 5, 4]} incurs costs 7 on {@code [0, 7]} at 3,
 *     3 on {@code [0, 3]} at 1, 4 on {@code [3, 7]} at 5, and 2 on {@code [3, 5]} at 4, totaling 7 + 3 + 4 + 2 = 16.
 *   </li>
 *   <li>
 *     Input: {@code n = 9, cuts = [5, 6, 1, 4, 2]}<br>
 *     Output: {@code 22}<br>
 *     Explanation: Cutting in order {@code [4, 2, 1, 6, 5]} incurs costs 9 on {@code [0, 9]} at 4,
 *     4 on {@code [0, 4]} at 2, 2 on {@code [0, 2]} at 1, 5 on {@code [4, 9]} at 6, and 2 on {@code [4, 6]} at 5,
 *     totaling 9 + 4 + 2 + 5 + 2 = 22.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Knuth Optimization</b> (Optimizations.md, Section 6).
 */
public class MinimumCostToCutStick {

    /**
     * Returns the minimum total cost to make all specified cuts on a stick of length {@code n}.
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
