package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

import java.util.Arrays;

/**
 * XOR Queries of a Subarray (LeetCode 1310).
 *
 * You are given an array arr of positive integers and an array
 * queries where queries[i] = [left, right]. For each query
 * i, compute the XOR of elements from left to right
 * inclusive: arr[left] ^ arr[left + 1] ^ ... ^ arr[right].
 *
 * Constraints:
 * - 1 <= arr.length, queries.length <= 3 * 10^4
 * - 0 <= arr[i] <= 10^9
 * - 0 <= left <= right < arr.length
 *
 * Examples:
 * Input: arr = [1, 3, 4, 8], queries = [[0, 1], [1, 2], [0, 3], [3, 3]]
 * Output: [2, 7, 14, 8]
 * Explanation: Query XORs are 1^3 = 2 for [0, 1], 3^4 = 7 for [1, 2], 1^3^4^8 = 14 for [0, 3], and 8 for [3, 3].
 *
 * Input: arr = [4, 8, 2, 10], queries = [[2, 3], [1, 3], [0, 0], [0, 3]]
 * Output: [8, 0, 4, 4]
 * Explanation: Query XORs are 2^10 = 8 for [2, 3], 8^2^10 = 0 for [1, 3], 4 for [0, 0], and 4^8^2^10 = 4 for [0, 3].
 *
 * Technique: Prefix XOR Array — Range XOR Queries
 * (PrefixSum.md section: "Basic > Range Queries > Range XOR Queries").
 */
public class P01_XorQueriesOfASubarray {

    /**
     * Answers each inclusive range XOR query.
     *
     * @param arr     the input integer array
     * @param queries array of [left, right] inclusive index pairs
     * @return array of XOR values for each query
     */
    public static int[] xorQueries(int[] arr, int[][] queries) {
        // TODO: Build a prefix XOR array and answer each query in O(1) time.
        return new int[0];
    }

    private static void check(String name, int[] expected, int[] actual) {
        boolean pass = Arrays.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + Arrays.toString(expected)
                + ", actual=" + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("example 1",
                new int[]{2, 7, 14, 8},
                xorQueries(new int[]{1, 3, 4, 8}, new int[][]{{0, 1}, {1, 2}, {0, 3}, {3, 3}}));
        check("example 2",
                new int[]{8, 0, 4, 4},
                xorQueries(new int[]{4, 8, 2, 10}, new int[][]{{2, 3}, {1, 3}, {0, 0}, {0, 3}}));
        check("single element repeated query",
                new int[]{7, 7},
                xorQueries(new int[]{7}, new int[][]{{0, 0}, {0, 0}}));
        check("all zeros",
                new int[]{0, 0},
                xorQueries(new int[]{0, 0, 0}, new int[][]{{0, 2}, {1, 1}}));
    }
}
