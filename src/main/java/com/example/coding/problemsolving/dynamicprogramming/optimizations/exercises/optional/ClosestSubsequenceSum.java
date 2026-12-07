package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Closest Subsequence Sum
 *
 * <p>You are given an integer array {@code nums} and an integer {@code goal}. You want to choose
 * a subsequence of {@code nums} (possibly empty, with sum {@code 0}) such that the sum of its
 * elements is as close as possible to {@code goal}. Return the minimum possible value of
 * {@code Math.abs(sum - goal)}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 40}</li>
 *   <li>{@code -10^7 <= nums[i] <= 10^7}</li>
 *   <li>{@code -10^9 <= goal <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code nums = [5, -7, 3, 5], goal = 6}<br>
 *     Output: {@code 0}<br>
 *     Explanation: Choosing the subsequence {@code [5, -7, 3, 5]} gives sum 5 + (-7) + 3 + 5 = 6,
 *     matching {@code goal = 6} with difference {@code |6 - 6| = 0}.
 *   </li>
 *   <li>
 *     Input: {@code nums = [7, -9, 15, -2], goal = -5}<br>
 *     Output: {@code 1}<br>
 *     Explanation: Choosing the subsequence {@code [7, -9, -2]} yields sum 7 + (-9) + (-2) = -4;
 *     no subsequence sums to -5, so the minimum difference is {@code |-4 - (-5)| = 1}.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Meet-in-the-Middle</b> (Optimizations.md, Section 10).
 */
public class ClosestSubsequenceSum {

    /**
     * Returns the minimum absolute difference between {@code goal} and any subsequence sum of {@code nums}.
     *
     * @param nums input array
     * @param goal target sum
     * @return minimum {@code |sum - goal|}
     */
    public static int minAbsDifference(int[] nums, int goal) {
        // TODO: Split nums into two halves, enumerate subset sums for each half, and combine via sorting/two-pointers.
        return 0;
    }

    private static void check(String name, int[] nums, int goal, int expected) {
        int actual = minAbsDifference(nums, goal);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("exact match", new int[] {5, -7, 3, 5}, 6, 0);
        check("off by one", new int[] {7, -9, 15, -2}, -5, 1);
        check("empty subsequence optimal", new int[] {1, 2, 3}, -7, 7);
        check("single element closer to zero", new int[] {10}, 4, 4);
        check("single element closer to element", new int[] {10}, 6, 4);
        check("empty array", new int[] {}, 5, 5);
    }
}
