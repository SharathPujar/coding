package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.optional;

import java.util.Arrays;

/**
 * Unbounded Knapsack
 *
 * Given n item types where the i-th type has weight weights[i] and
 * value values[i], and a knapsack of capacity capacity, find the maximum total
 * value achievable. Each item type may be chosen an unlimited number of times.
 *
 * Constraints:
 * - 0 <= capacity <= 10^4
 * - weights.length == values.length
 * - weights[i] >= 1, values[i] >= 0
 *
 * Examples:
 * Input: capacity = 100, weights = [1, 50], values = [1, 30]
 * Output: 100
 * Explanation: Item 0 (weight 1, value 1) can be reused 100 times for value 100, beating item 1 (weight 50, value 30, at most 60 for two).
 *
 * Input: capacity = 8, weights = [1, 3, 4, 5], values = [10, 40, 50, 70]
 * Output: 110
 * Explanation: Taking item 1 (weight 3, value 40) and item 3 (weight 5, value 70) fills capacity 3 + 5 = 8 for maximum value 40 + 70 = 110.
 *
 * Technique: Unbounded Knapsack (see Knapsack.md section "Unbounded Knapsack").
 */
public class P02_UnboundedKnapsack {

    public static int maxValue(int capacity, int[] weights, int[] values) {
        // TODO: implement using unbounded knapsack DP (ascending capacity loop)
        return 0;
    }

    public static void main(String[] args) {
        runTest("Small unit weight wins", 100, new int[]{1, 50}, new int[]{1, 30}, 100);
        runTest("Multiple item reuse", 8, new int[]{1, 3, 4, 5}, new int[]{10, 40, 50, 70}, 110);
        runTest("Repeated best ratio", 10, new int[]{2, 3, 5}, new int[]{5, 8, 14}, 28);
        runTest("Zero capacity", 0, new int[]{2, 3}, new int[]{5, 8}, 0);
        runTest("Empty items", 5, new int[]{}, new int[]{}, 0);
        runTest("No item fits", 3, new int[]{4, 6}, new int[]{10, 20}, 0);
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
