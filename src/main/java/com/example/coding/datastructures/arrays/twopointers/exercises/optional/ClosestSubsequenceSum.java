package com.example.coding.datastructures.arrays.twopointers.exercises.optional;

import java.util.Arrays;

/**
 * Closest Subsequence Sum.
 *
 * <p>You are given an integer array {@code nums} and an integer {@code goal}. You want to choose
 * a subsequence of {@code nums} such that the sum of its elements is as close as possible to
 * {@code goal}. That is, if the sum of the subsequence's elements is {@code sum}, you want to
 * minimize the absolute difference {@code Math.abs(sum - goal)}. Note that an empty subsequence
 * has a sum of {@code 0}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 40}</li>
 *   <li>{@code -10^7 <= nums[i] <= 10^7}</li>
 *   <li>{@code -10^9 <= goal <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:       nums = [5, -7, 3, 5], goal = 6
 * Output:      0
 * Explanation: Choosing the full subsequence [5, -7, 3, 5] gives sum 5 + (-7) + 3 + 5 = 6,
 *              so Math.abs(6 - 6) = 0, which is the minimum possible difference.
 *
 * Input:       nums = [7, -9, 15, -2], goal = -5
 * Output:      1
 * Explanation: Choosing subsequence [7, -9, -2] (indices 0, 1, 3) gives sum 7 + (-9) + (-2) = -4,
 *              so Math.abs(-4 - (-5)) = 1; no subsequence sums to -5.
 * </pre>
 *
 * <p>Technique practised: Two Arrays — Meet in the Middle - Subset Sum
 * (see {@code TwoPointers.md}).
 */
public class ClosestSubsequenceSum {

    /**
     * Returns the minimum possible value of {@code Math.abs(subsequenceSum - goal)}.
     *
     * @param nums the input array of integers
     * @param goal the target sum
     * @return minimum absolute difference between any subsequence sum and {@code goal}
     */
    public static int minAbsDifference(int[] nums, int goal) {
        // TODO: Split nums into two halves, generate sorted subset sums for each half, and combine with two pointers or binary search.
        return 0;
    }

    private static void runTest(String name, int[] nums, int goal, int expected) {
        int actual = minAbsDifference(Arrays.copyOf(nums, nums.length), goal);
        boolean passed = (expected == actual);
        System.out.printf("[%s] %s | expected=%d, actual=%d%n",
                passed ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Exact match using all elements", new int[]{5, -7, 3, 5}, 6, 0);
        runTest("Closest sum differs by 1", new int[]{7, -9, 15, -2}, -5, 1);
        runTest("Empty subsequence is closest", new int[]{1, 2, 3}, -7, 7);
        runTest("Single element exact match", new int[]{10}, 10, 0);
        runTest("Goal zero with negative elements", new int[]{-5, -3}, 0, 0);
    }
}
