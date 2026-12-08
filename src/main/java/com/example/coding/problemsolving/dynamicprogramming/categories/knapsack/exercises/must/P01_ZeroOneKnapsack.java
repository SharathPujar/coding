package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.must;

import java.util.Arrays;

/**
 * 0/1 Knapsack
 *
 * Given n items where the i-th item has weight weights[i] and value
 * values[i], and a knapsack of capacity capacity, find the maximum total value
 * you can carry without exceeding capacity. Each item may be chosen at most once.
 *
 * Constraints:
 * - 0 <= capacity <= 10^4
 * - weights.length == values.length
 * - weights[i] >= 1, values[i] >= 0
 *
 * Examples:
 * Input: capacity = 4, weights = [4, 5, 1], values = [1, 2, 3]
 * Output: 3
 * Explanation: Item 2 (weight 1, value 3) alone gives value 3; item 1 (weight 5) exceeds capacity 4, and item 0 + item 2 (weight 5) cannot both fit.
 *
 * Input: capacity = 7, weights = [1, 3, 4, 5], values = [1, 4, 5, 7]
 * Output: 9
 * Explanation: Taking item 1 (weight 3, value 4) and item 2 (weight 4, value 5) uses exact capacity 3 + 4 = 7 for maximum value 4 + 5 = 9.
 *
 * Technique: 0/1 Knapsack (see Knapsack.md section "0/1 Knapsack").
 */
public class P01_ZeroOneKnapsack {

    public static int maxValue(int capacity, int[] weights, int[] values) {
        // TODO: implement using 0/1 knapsack DP (1D descending capacity loop)
        return 0;
    }

    public static void main(String[] args) {
        runTest("Basic small capacity", 4, new int[]{4, 5, 1}, new int[]{1, 2, 3}, 3);
        runTest("Classic combination", 7, new int[]{1, 3, 4, 5}, new int[]{1, 4, 5, 7}, 9);
        runTest("Standard three items", 50, new int[]{10, 20, 30}, new int[]{60, 100, 120}, 220);
        runTest("Zero capacity", 0, new int[]{1, 2}, new int[]{10, 20}, 0);
        runTest("Empty items", 5, new int[]{}, new int[]{}, 0);
        runTest("No item fits", 3, new int[]{4, 5}, new int[]{10, 20}, 0);
    }

    private static void runTest(
            String name, int capacity, int[] weights, int[] values, int expected) {
        int actual = maxValue(capacity, weights, values);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | capacity=%d, weights=%s, values=%s | expected=%d, actual=%d%n",
                status,
                name,
                capacity,
                Arrays.toString(weights),
                Arrays.toString(values),
                expected,
                actual);
    }
}
