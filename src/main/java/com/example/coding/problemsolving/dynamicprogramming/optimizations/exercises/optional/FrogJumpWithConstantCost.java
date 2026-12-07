package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Frog Jump with Constant Cost (Frog 3)
 *
 * <p>There are {@code n} stones with non-decreasing heights {@code heights[0] <= heights[1] <= ... <= heights[n - 1]}.
 * A frog starts on stone {@code 0} and wants to reach stone {@code n - 1}. Jumping from stone
 * {@code i} to stone {@code j} ({@code j > i}) costs {@code (heights[j] - heights[i])^2 + c}.
 * Return the minimum total cost to reach stone {@code n - 1}.
 *
 * <p>Expanding the transition {@code dp[j] = min_{i < j} (-2 * heights[i] * heights[j] + (dp[i] + heights[i]^2)) + heights[j]^2 + c}
 * reveals a linear function of {@code heights[j]}, making this a classic Convex Hull Trick problem.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= heights.length <= 2 * 10^5}</li>
 *   <li>{@code 1 <= heights[0] <= ... <= heights[n - 1] <= 10^6}</li>
 *   <li>{@code 0 <= c <= 10^{12}}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code heights = [1, 2, 3, 4, 5], c = 6}<br>
 *     Output: {@code 20}<br>
 *     Explanation: Jump {@code 0 -> 2 -> 4}: {@code 0 -> 2} (height 1 to 3) costs {@code (3 - 1)^2 + 6 = 10},
 *     and {@code 2 -> 4} (height 3 to 5) costs {@code (5 - 3)^2 + 6 = 10}, totaling 10 + 10 = 20.
 *   </li>
 *   <li>
 *     Input: {@code heights = [1, 3, 4, 5, 10], c = 5}<br>
 *     Output: {@code 48}<br>
 *     Explanation: Jump {@code 0 -> 1 -> 3 -> 4}: costs are {@code (3 - 1)^2 + 5 = 9},
 *     {@code (5 - 3)^2 + 5 = 9}, and {@code (10 - 5)^2 + 5 = 30}, for a total of 9 + 9 + 30 = 48.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Convex Hull Trick</b> (Optimizations.md, Section 7).
 */
public class FrogJumpWithConstantCost {

    /**
     * Returns the minimum total jump cost from stone 0 to stone {@code heights.length - 1}.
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
