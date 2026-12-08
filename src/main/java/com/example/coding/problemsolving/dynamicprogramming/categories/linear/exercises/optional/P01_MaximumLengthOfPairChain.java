package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises.optional;

import java.util.Arrays;

/**
 * Maximum Length of Pair Chain
 *
 * You are given an array of n pairs pairs where pairs[i] = [left_i, right_i]
 * and left_i < right_i. A pair p2 = [c, d] follows a pair p1 = [a, b] if
 * b < c. A chain of pairs can be formed in this fashion. Return the length of the longest
 * chain which can be formed. You do not need to use up all the given intervals, and you can select
 * pairs in any order.
 *
 * Constraints:
 * - 0 <= pairs.length <= 1000
 * - -1000 <= left_i < right_i <= 1000
 *
 * Examples:
 * -
 * Input: pairs = [[1, 2], [2, 3], [3, 4]]
 * Output: 2
 * Explanation: Neither [2, 3] after [1, 2] (2 < 2 is false) nor [3, 4]
 * after [2, 3] (3 < 3 is false) is valid; indices 0 and 2 form [1, 2] -> [3, 4] (dp = [1, 1, 2]).
 *
 * -
 * Input: pairs = [[1, 2], [7, 8], [4, 5]]
 * Output: 3
 * Explanation: Reordering by start/end to indices 0, 2, and 1 gives [1, 2] -> [4, 5] -> [7, 8];
 * since 2 < 4 and 5 < 7, all 3 pairs chain together (dp = [1, 2, 3] after sorting).
 *
 * Technique: Longest Increasing Subsequence (LIS) variant over sorted pairs
 * (see Linear.md -> "Examples -> Longest Increasing Subsequence (LIS)").
 */
public class P01_MaximumLengthOfPairChain {

    public static int findLongestChain(int[][] pairs) {
        // TODO: Sort pairs and apply LIS-style linear DP where dp[i] is the longest chain ending at i.
        return 0;
    }

    private static void check(String name, int[][] pairs, int expected) {
        int actual = findLongestChain(pairs);
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s %s: expected=%d, actual=%d%n",
                status, name, Arrays.deepToString(pairs), expected, actual);
    }

    public static void main(String[] args) {
        check("Empty pairs", new int[][]{}, 0);
        check("Single pair", new int[][]{{1, 2}}, 1);
        check("Touching boundaries", new int[][]{{1, 2}, {2, 3}, {3, 4}}, 2);
        check("Unsorted chain", new int[][]{{1, 2}, {7, 8}, {4, 5}}, 3);
        check("Wide enclosing pair", new int[][]{{1, 10}, {2, 3}, {4, 5}, {6, 7}}, 3);
        check("Negative coordinates", new int[][]{{-6, -2}, {-1, 3}, {4, 5}, {-10, -7}}, 4);
    }
}
