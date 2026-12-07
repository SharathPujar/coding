package com.example.coding.datastructures.arrays.prefixsum.exercises.must;

import java.util.Arrays;

/**
 * Range Sum Queries (LeetCode 303 style).
 *
 * <p>Given an integer array {@code nums} and an array of inclusive index pairs
 * {@code queries} where {@code queries[i] = [left, right]}, return an array
 * {@code result} such that {@code result[i]} is the sum of elements in
 * {@code nums} from index {@code left} to {@code right} inclusive.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^4}</li>
 *   <li>{@code -10^5 <= nums[i] <= 10^5}</li>
 *   <li>{@code 0 <= left <= right < nums.length}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [-2, 0, 3, -5, 2, -1], queries = [[0, 2], [2, 5], [0, 5]]
 * Output: [1, -1, -3]
 * Explanation: Sums are (-2 + 0 + 3) = 1 for [0, 2], (3 - 5 + 2 - 1) = -1 for [2, 5], and (-2 + 0 + 3 - 5 + 2 - 1) = -3 for [0, 5].
 *
 * Input: nums = [5], queries = [[0, 0]]
 * Output: [5]
 * Explanation: Query [0, 0] spans only nums[0], giving sum 5.
 * </pre>
 *
 * <p>Technique: Basic Prefix Sum — Range Sum Queries
 * ({@code PrefixSum.md} section: "Basic > Range Queries > Range Sum Queries").
 */
public class RangeSumQueries {

    /**
     * Computes the sum of elements for each inclusive range query.
     *
     * @param nums    the input integer array
     * @param queries array of [left, right] inclusive index pairs
     * @return array of range sums corresponding to each query
     */
    public static int[] rangeSumQueries(int[] nums, int[][] queries) {
        // TODO: Build a prefix sum array and answer each query in O(1) time.
        return new int[0];
    }

    private static void check(String name, int[] expected, int[] actual) {
        boolean pass = Arrays.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + Arrays.toString(expected)
                + ", actual=" + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("standard mixed values",
                new int[]{1, -1, -3},
                rangeSumQueries(new int[]{-2, 0, 3, -5, 2, -1}, new int[][]{{0, 2}, {2, 5}, {0, 5}}));
        check("single element",
                new int[]{5},
                rangeSumQueries(new int[]{5}, new int[][]{{0, 0}}));
        check("all negative values",
                new int[]{-9, -1, -10},
                rangeSumQueries(new int[]{-1, -2, -3, -4}, new int[][]{{1, 3}, {0, 0}, {0, 3}}));
        check("empty queries",
                new int[]{},
                rangeSumQueries(new int[]{1, 2, 3}, new int[][]{}));
    }
}
