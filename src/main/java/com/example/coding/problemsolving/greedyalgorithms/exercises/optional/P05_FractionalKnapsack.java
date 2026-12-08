package com.example.coding.problemsolving.greedyalgorithms.exercises.optional;

/**
 * Fractional Knapsack Problem.
 *
 * Given n items where item i has weight weights[i] and value
 * values[i], and a knapsack with maximum weight capacity capacity, find the
 * maximum total value you can carry. You are allowed to take fractions of any item.
 *
 * Constraints:
 * - 0 <= weights.length == values.length <= 10^5
 * - 1 <= weights[i], values[i] <= 10^6
 * - 0 <= capacity <= 10^9
 *
 * Examples:
 * -
 * Input: weights = [10, 20, 30], values = [60, 100, 120], capacity = 50
 * Output: 240.0
 * Explanation: Value/weight ratios are 6.0 (item 0), 5.0 (item 1), and 4.0 (item 2). Take
 * all of item 0 (wt 10, val 60) and item 1 (wt 20, val 100), leaving capacity 20 for 20/30
 * of item 2 (val 80), totaling 60 + 100 + 80 = 240.0.
 *
 * -
 * Input: weights = [10], values = [25], capacity = 4
 * Output: 10.0
 * Explanation: Only item 0 is available (ratio 2.5); since capacity is 4 < 10, take
 * 4/10 of item 0 for a value of 25 * (4.0 / 10) = 10.0.
 *
 * Technique: Greedy by Value-to-Weight Ratio — "4. Resource Allocation (Knapsack Variations)"
 * and "Example 1: The Fractional Knapsack Problem" in GreedyAlgorithms.md.
 */
public class P05_FractionalKnapsack {

    /**
     * Returns the maximum obtainable value for the given knapsack capacity.
     *
     * @param weights  item weights
     * @param values   item values
     * @param capacity maximum knapsack weight capacity
     * @return maximum total value (fractions allowed)
     */
    public static double maxValue(int[] weights, int[] values, int capacity) {
        // TODO: Sort items by descending value/weight ratio and fill greedily up to capacity.
        return 0.0;
    }

    private static void check(String name, int[] weights, int[] values, int capacity, double expected) {
        double actual = maxValue(weights, values, capacity);
        String status = (Math.abs(actual - expected) < 1e-6) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | expected=%.4f, actual=%.4f%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        check("notes example", new int[]{10, 20, 30}, new int[]{60, 100, 120}, 50, 240.0);
        check("unsorted with low-ratio item", new int[]{10, 40, 20, 30}, new int[]{60, 40, 100, 120}, 50, 240.0);
        check("capacity exceeds all weights", new int[]{10, 20}, new int[]{50, 100}, 100, 150.0);
        check("partial single item", new int[]{10}, new int[]{25}, 4, 10.0);
        check("zero capacity", new int[]{10}, new int[]{50}, 0, 0.0);
        check("empty items", new int[]{}, new int[]{}, 10, 0.0);
    }
}
