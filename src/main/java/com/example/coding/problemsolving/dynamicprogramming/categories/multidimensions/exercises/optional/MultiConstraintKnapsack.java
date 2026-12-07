package com.example.coding.problemsolving.dynamicprogramming.categories.multidimensions.exercises.optional;

/**
 * 0/1 Knapsack with Weight and Volume Constraints.
 *
 * <p>Given {@code n} items, where item {@code i} has weight {@code weights[i]}, volume
 * {@code volumes[i]}, and value {@code values[i]}, find the maximum total value obtainable by
 * selecting a subset of items (each at most once) such that the total weight does not exceed
 * {@code maxWeight} and the total volume does not exceed {@code maxVolume}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 100}</li>
 *   <li>{@code 0 <= maxWeight, maxVolume <= 200}</li>
 *   <li>All weights, volumes, and values are non-negative integers.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: weights = [2, 3, 4], volumes = [3, 2, 4], values = [3, 4, 5], maxWeight = 5, maxVolume = 5
 * Output: 7 (pick items 0 and 1)
 * Explanation: Items 0 and 1 have total weight 2 + 3 = 5 <= 5, total volume 3 + 2 = 5 <= 5, and value 3 + 4 = 7.
 *              Item 2 (weight 4, volume 4, value 5) leaves only (1, 1) capacity, so no other item fits with it.
 *
 * Input: weights = [1, 2, 3], volumes = [3, 2, 1], values = [10, 15, 20], maxWeight = 3, maxVolume = 3
 * Output: 20 (pick item 2)
 * Explanation: Items 0 and 1 together fit weight (1 + 2 = 3) but exceed maxVolume (3 + 2 = 5 > 3),
 *              and item 2 already uses weight 3; picking item 2 alone gives the highest value (20).
 * </pre>
 *
 * <p>Technique practised: 3D DP with item index and multiple capacity constraints
 * (MultiDimensions.md - "3D DP Example: 0/1 Knapsack with Multiple Constraint").
 */
public class MultiConstraintKnapsack {

    /**
     * Returns the maximum value achievable within both {@code maxWeight} and {@code maxVolume}.
     *
     * @param weights   item weights
     * @param volumes   item volumes
     * @param values    item values
     * @param maxWeight maximum allowed total weight
     * @param maxVolume maximum allowed total volume
     * @return maximum achievable value
     */
    public static int maxValue(
            int[] weights, int[] volumes, int[] values, int maxWeight, int maxVolume) {
        // TODO: Implement 3D DP where dp[i][w][v] tracks best value using first i items within w and v.
        return 0;
    }

    public static void main(String[] args) {
        check("combine two items",
                new int[] {2, 3, 4}, new int[] {3, 2, 4}, new int[] {3, 4, 5}, 5, 5, 7);
        check("single high-value item",
                new int[] {1, 2, 3}, new int[] {3, 2, 1}, new int[] {10, 15, 20}, 3, 3, 20);
        check("no items",
                new int[] {}, new int[] {}, new int[] {}, 5, 5, 0);
        check("zero weight capacity",
                new int[] {1, 2}, new int[] {1, 2}, new int[] {10, 20}, 0, 5, 0);
        check("zero volume capacity",
                new int[] {1, 2}, new int[] {1, 2}, new int[] {10, 20}, 5, 0, 0);
        check("none fit weight",
                new int[] {5, 6}, new int[] {1, 1}, new int[] {10, 20}, 4, 10, 0);
        check("greedy value fails",
                new int[] {2, 2, 3, 1}, new int[] {2, 2, 4, 1}, new int[] {6, 6, 10, 4}, 4, 4, 12);
    }

    private static void check(
            String name,
            int[] weights,
            int[] volumes,
            int[] values,
            int maxWeight,
            int maxVolume,
            int expected) {
        int actual = maxValue(weights, volumes, values, maxWeight, maxVolume);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s]: expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
