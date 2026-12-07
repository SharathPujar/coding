package com.example.coding.problemsolving.greedyalgorithms.exercises;

/**
 * Fractional Knapsack Problem.
 *
 * <p>Given {@code n} items where item {@code i} has weight {@code weights[i]} and value
 * {@code values[i]}, and a knapsack with maximum weight capacity {@code capacity}, find the
 * maximum total value you can carry. You are allowed to take fractions of any item.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= weights.length == values.length <= 10^5}</li>
 *   <li>{@code 1 <= weights[i], values[i] <= 10^6}</li>
 *   <li>{@code 0 <= capacity <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code weights = [10, 20, 30], values = [60, 100, 120], capacity = 50} -&gt; {@code 240.0}
 *       (take all of item 0 and 1, and 20/30 of item 2: 60 + 100 + 80 = 240.0)</li>
 *   <li>{@code weights = [10], values = [25], capacity = 4} -&gt; {@code 10.0}</li>
 * </ul>
 *
 * <p>Technique: Greedy by Value-to-Weight Ratio — "4. Resource Allocation (Knapsack Variations)"
 * and "Example 1: The Fractional Knapsack Problem" in GreedyAlgorithms.md.
 */
public class FractionalKnapsack {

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
