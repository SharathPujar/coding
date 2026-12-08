package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Frog Jump with Constant Cost (Frog 3)
 *
 * There are n stones with non-decreasing heights heights[0] <= heights[1] <= ... <= heights[n - 1].
 * A frog starts on stone 0 and wants to reach stone n - 1. Jumping from stone
 * i to stone j (j > i) costs (heights[j] - heights[i])^2 + c.
 * Return the minimum total cost to reach stone n - 1.
 *
 * Expanding the transition dp[j] = min_{i < j} (-2 * heights[i] * heights[j] + (dp[i] + heights[i]^2)) + heights[j]^2 + c
 * reveals a linear function of heights[j], making this a classic Convex Hull Trick problem.
 *
 * Constraints:
 * - 1 <= heights.length <= 2 * 10^5
 * - 1 <= heights[0] <= ... <= heights[n - 1] <= 10^6
 * - 0 <= c <= 10^{12}
 *
 * Examples:
 * -
 * Input: heights = [1, 2, 3, 4, 5], c = 6
 * Output: 20
 * Explanation: Jump 0 -> 2 -> 4: 0 -> 2 (height 1 to 3) costs (3 - 1)^2 + 6 = 10,
 * and 2 -> 4 (height 3 to 5) costs (5 - 3)^2 + 6 = 10, totaling 10 + 10 = 20.
 *
 * -
 * Input: heights = [1, 3, 4, 5, 10], c = 5
 * Output: 48
 * Explanation: Jump 0 -> 1 -> 3 -> 4: costs are (3 - 1)^2 + 5 = 9,
 * (5 - 3)^2 + 5 = 9, and (10 - 5)^2 + 5 = 30, for a total of 9 + 9 + 30 = 48.
 *
 * Technique practised: Convex Hull Trick (Optimizations.md, Section 7).
 */
public class P07_FrogJumpWithConstantCost {

    /**
     * Returns the minimum total jump cost from stone 0 to stone heights.length - 1.
     *
     * @param heights non-decreasing stone heights
     * @param c constant per-jump penalty
     * @return minimum total cost
     */
    public static long minJumpCost(int[] heights, long c) {
        // TODO: Implement using Convex Hull Trick (monotonic deque of lines or Li Chao tree).
        return 0L;
    }

    private static void check(String name, int[] heights, long c, long expected) {
        long actual = minJumpCost(heights, c);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("single stone", new int[] {10}, 5L, 0L);
        check("two stones", new int[] {1, 3}, 10L, 14L);
        check("uniform steps", new int[] {1, 2, 3, 4, 5}, 6L, 20L);
        check("non-uniform heights", new int[] {1, 3, 4, 5, 10}, 5L, 48L);
        check("zero constant cost", new int[] {1, 4, 7, 10}, 0L, 27L);
    }
}
