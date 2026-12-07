package com.example.coding.problemsolving.dynamicprogramming.categories.linear.exercises;

import java.util.Arrays;

/**
 * Maximum Length of Pair Chain
 *
 * <p>You are given an array of {@code n} pairs {@code pairs} where {@code pairs[i] = [left_i, right_i]}
 * and {@code left_i < right_i}. A pair {@code p2 = [c, d]} follows a pair {@code p1 = [a, b]} if
 * {@code b < c}. A chain of pairs can be formed in this fashion. Return the length of the longest
 * chain which can be formed. You do not need to use up all the given intervals, and you can select
 * pairs in any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= pairs.length <= 1000}</li>
 *   <li>{@code -1000 <= left_i < right_i <= 1000}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code [[1, 2], [2, 3], [3, 4]]} -> Output: {@code 2} ({@code [1, 2] -> [3, 4]})</li>
 *   <li>Input: {@code [[1, 2], [7, 8], [4, 5]]} -> Output: {@code 3} ({@code [1, 2] -> [4, 5] -> [7, 8]})</li>
 * </ul>
 *
 * <p>Technique: Longest Increasing Subsequence (LIS) variant over sorted pairs
 * (see {@code Linear.md} -> "Examples -> Longest Increasing Subsequence (LIS)").
 */
public class MaximumLengthOfPairChain {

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
