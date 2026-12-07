package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Make Array Non-Decreasing (Minimum L1 Cost)
 *
 * <p>Given an integer array {@code nums}, in one operation you may increment or decrement any
 * element by {@code 1} at cost {@code 1}. Return the minimum total cost
 * {@code sum_{i=0}^{n-1} |nums[i] - b[i]|} to obtain a non-decreasing array {@code b} satisfying
 * {@code b[0] <= b[1] <= ... <= b[n - 1]}.
 *
 * <p>The prefix-minimum DP cost function {@code f_i(x)} is convex and piecewise linear with integer
 * slopes, which can be maintained in {@code O(n log n)} time using a max-heap of slope-change
 * points (Slope Trick).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 2 * 10^5}</li>
 *   <li>{@code -10^9 <= nums[i] <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code nums = [3, 1, 2]}<br>
 *     Output: {@code 2}<br>
 *     Explanation: Adjusting {@code nums} to {@code [1, 1, 2]} (or {@code [2, 2, 2]}) costs
 *     {@code |3 - 1| + |1 - 1| + |2 - 2| = 2}; fixing the inversion {@code (3, 1)} requires at least 3 - 1 = 2.
 *   </li>
 *   <li>
 *     Input: {@code nums = [1, 5, 2, 6, 3]}<br>
 *     Output: {@code 6}<br>
 *     Explanation: Adjusting {@code nums} to {@code [1, 2, 2, 3, 3]} gives total L1 cost
 *     {@code |1 - 1| + |5 - 2| + |2 - 2| + |6 - 3| + |3 - 3| = 0 + 3 + 0 + 3 + 0 = 6}.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Slope Trick</b> (Optimizations.md, Section 14).
 */
public class MakeArrayNonDecreasing {

    /**
     * Returns the minimum L1 modification cost to make {@code nums} non-decreasing.
     *
     * @param nums input integer array
     * @return minimum total cost
     */
    public static long minCostToMakeNonDecreasing(int[] nums) {
        // TODO: Implement using Slope Trick with a max-heap tracking slope change points.
        return 0L;
    }

    private static void check(String name, int[] nums, long expected) {
        long actual = minCostToMakeNonDecreasing(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("empty array", new int[] {}, 0L);
        check("single element", new int[] {5}, 0L);
        check("already non-decreasing", new int[] {1, 2, 3, 4}, 0L);
        check("two decreasing elements", new int[] {5, 1}, 4L);
        check("three elements", new int[] {3, 1, 2}, 2L);
        check("zig-zag five elements", new int[] {1, 5, 2, 6, 3}, 6L);
        check("strictly decreasing", new int[] {10, 8, 6, 4, 2}, 12L);
    }
}
