package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Make Array Non-Decreasing (Minimum L1 Cost)
 *
 * Given an integer array nums, in one operation you may increment or decrement any
 * element by 1 at cost 1. Return the minimum total cost
 * sum_{i=0}^{n-1} |nums[i] - b[i]| to obtain a non-decreasing array b satisfying
 * b[0] <= b[1] <= ... <= b[n - 1].
 *
 * The prefix-minimum DP cost function f_i(x) is convex and piecewise linear with integer
 * slopes, which can be maintained in O(n log n) time using a max-heap of slope-change
 * points (Slope Trick).
 *
 * Constraints:
 * - 0 <= nums.length <= 2 * 10^5
 * - -10^9 <= nums[i] <= 10^9
 *
 * Examples:
 * -
 * Input: nums = [3, 1, 2]
 * Output: 2
 * Explanation: Adjusting nums to [1, 1, 2] (or [2, 2, 2]) costs
 * |3 - 1| + |1 - 1| + |2 - 2| = 2; fixing the inversion (3, 1) requires at least 3 - 1 = 2.
 *
 * -
 * Input: nums = [1, 5, 2, 6, 3]
 * Output: 6
 * Explanation: Adjusting nums to [1, 2, 2, 3, 3] gives total L1 cost
 * |1 - 1| + |5 - 2| + |2 - 2| + |6 - 3| + |3 - 3| = 0 + 3 + 0 + 3 + 0 = 6.
 *
 * Technique practised: Slope Trick (Optimizations.md, Section 14).
 */
public class P14_MakeArrayNonDecreasing {

    /**
     * Returns the minimum L1 modification cost to make nums non-decreasing.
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
