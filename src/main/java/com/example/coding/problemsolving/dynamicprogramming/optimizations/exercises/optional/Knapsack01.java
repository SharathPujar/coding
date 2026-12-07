package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * 0/1 Knapsack
 *
 * <p>Given {@code n} items where the {@code i}-th item has weight {@code weights[i]} and value
 * {@code values[i]}, and a knapsack with maximum weight capacity {@code capacity}, determine the
 * maximum total value you can carry without exceeding {@code capacity}. Each item can be included
 * at most once.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= capacity <= 10^4}</li>
 *   <li>{@code 0 <= weights.length == values.length <= 10^3}</li>
 *   <li>{@code 1 <= weights[i], 0 <= values[i]}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code capacity = 4, weights = [4, 5, 1], values = [1, 2, 3]}<br>
 *     Output: {@code 3}<br>
 *     Explanation: Item 1 (weight 5) exceeds capacity 4, and items 0 and 2 together weigh 4 + 1 = 5 &gt; 4;
 *     taking item 2 alone (weight 1, value 3) beats item 0 (weight 4, value 1).
 *   </li>
 *   <li>
 *     Input: {@code capacity = 7, weights = [1, 3, 4, 5], values = [1, 4, 5, 7]}<br>
 *     Output: {@code 9}<br>
 *     Explanation: Selecting items 1 and 2 (weights 3 + 4 = 7 &lt;= 7) gives value 4 + 5 = 9,
 *     which beats items 0 and 3 (weight 1 + 5 = 6, value 1 + 7 = 8).
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Tabulation</b> (Optimizations.md, Section 2).
 */
public class Knapsack01 {

    /**
     * Returns the maximum achievable value within the given knapsack capacity.
     *
     * @param capacity maximum weight capacity of the knapsack
     * @param weights item weights
     * @param values item values
     * @return maximum total value
     */
    public static int maxKnapsackValue(int capacity, int[] weights, int[] values) {
        // TODO: Implement using bottom-up DP tabulation.
        return 0;
    }

    private static void check(String name, int capacity, int[] weights, int[] values, int expected) {
        int actual = maxKnapsackValue(capacity, weights, values);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("zero capacity", 0, new int[] {1, 2}, new int[] {10, 20}, 0);
        check("no items", 5, new int[] {}, new int[] {}, 0);
        check("single light item wins", 4, new int[] {4, 5, 1}, new int[] {1, 2, 3}, 3);
        check("pair beats single heavy", 7, new int[] {1, 3, 4, 5}, new int[] {1, 4, 5, 7}, 9);
        check("classic 50 capacity", 50, new int[] {10, 20, 30}, new int[] {60, 100, 120}, 220);
        check("all too heavy", 3, new int[] {4, 5, 6}, new int[] {10, 20, 30}, 0);
    }
}
