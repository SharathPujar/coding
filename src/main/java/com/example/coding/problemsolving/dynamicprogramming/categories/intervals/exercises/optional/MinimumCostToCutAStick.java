package com.example.coding.problemsolving.dynamicprogramming.categories.intervals.exercises.optional;

import java.util.Arrays;

/**
 * Minimum Cost to Cut a Stick
 *
 * <p>Given a wooden stick of length {@code n} units (labeled from {@code 0} to {@code n}), and an
 * integer array {@code cuts} where {@code cuts[i]} denotes a position you should perform a cut at.
 * You can perform the cuts in any order. The cost of one cut is the length of the stick to be cut,
 * and the total cost is the sum of costs of all cuts. When you cut a stick, it is split into two
 * smaller sticks whose lengths sum to the length of the stick before the cut.
 *
 * <p>Return the minimum total cost of the cuts.
 *
 * <p>Constraints:
 * <ul>
 *   <li>2 &lt;= n &lt;= 10^6</li>
 *   <li>0 &lt;= cuts.length &lt;= min(n - 1, 100)</li>
 *   <li>1 &lt;= cuts[i] &lt;= n - 1</li>
 *   <li>All integers in {@code cuts} are distinct.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 7, cuts = [1, 3, 4, 5]
 * Output: 16
 * Explanation: Cut in order [3, 5, 1, 4]: cut [0, 7] at 3 (cost 7), [0, 3] at 1 (cost 3),
 *   [3, 7] at 5 (cost 4), and [3, 5] at 4 (cost 2), totaling 7 + 3 + 4 + 2 = 16.
 *
 * Input: n = 9, cuts = [5, 6, 1, 4, 2]
 * Output: 22
 * Explanation: Cut in order [4, 2, 1, 6, 5]: cut [0, 9] at 4 (cost 9), [0, 4] at 2 (cost 4),
 *   [0, 2] at 1 (cost 2), [4, 9] at 6 (cost 5), and [4, 6] at 5 (cost 2), totaling 22.
 * </pre>
 *
 * <p>Technique: Merging Intervals — Pivot {@code k} with sorted boundary endpoints {@code [0, ...cuts, n]}
 * (choosing the first cut {@code k} inside {@code (i, j)}, see {@code Intervals.md} ->
 * "Merging Intervals / Template (split point k)").
 */
public class MinimumCostToCutAStick {

    public static int minCost(int n, int[] cuts) {
        // TODO: Implement using Merging Intervals DP on sorted cuts padded with 0 and n.
        return 0;
    }

    private static void check(String name, int n, int[] cuts, int expected) {
        int actual = minCost(n, cuts);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | n=" + n + ", cuts=" + Arrays.toString(cuts)
                + " | expected=" + expected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("stick length 7", 7, new int[]{1, 3, 4, 5}, 16);
        check("unsorted cuts length 9", 9, new int[]{5, 6, 1, 4, 2}, 22);
        check("single cut edge case", 10, new int[]{5}, 10);
        check("no cuts edge case", 5, new int[]{}, 0);
    }
}
