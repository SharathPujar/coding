package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.optional;

import java.util.Arrays;

/**
 * Subset Sum
 *
 * <p>Given an array of non-negative integers {@code nums} and a non-negative integer
 * {@code target}, return {@code true} if some subset of {@code nums} sums to exactly
 * {@code target}, or {@code false} otherwise. Each element may be used at most once.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 200}</li>
 *   <li>{@code 0 <= nums[i] <= 10^4}</li>
 *   <li>{@code 0 <= target <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [3, 34, 4, 12, 5, 2], target = 9
 * Output: true
 * Explanation: The subset [4, 5] (indices 2 and 4) sums to 4 + 5 = 9 (as does [3, 4, 2]).
 *
 * Input: nums = [3, 34, 4, 12, 5, 2], target = 30
 * Output: false
 * Explanation: Element 34 exceeds 30 so it cannot be used, and the remaining elements [3, 4, 12, 5, 2] sum to only 26 < 30.
 * </pre>
 *
 * <p>Technique: Subset Sum (see {@code Knapsack.md} section "Subset Sum").
 */
public class SubsetSum {

    public static boolean hasSubsetSum(int[] nums, int target) {
        // TODO: implement using 1D boolean DP (descending sum loop) or BitSet
        return false;
    }

    public static void main(String[] args) {
        runTest("Reachable subset", new int[]{3, 34, 4, 12, 5, 2}, 9, true);
        runTest("Unreachable target", new int[]{3, 34, 4, 12, 5, 2}, 30, false);
        runTest("Exact match with duplicates", new int[]{1, 5, 11, 5}, 11, true);
        runTest("Empty array, zero target", new int[]{}, 0, true);
        runTest("Empty array, positive target", new int[]{}, 5, false);
        runTest("Non-empty array, zero target", new int[]{2, 4, 6}, 0, true);
        runTest("Target exceeds total sum", new int[]{1, 2, 3}, 7, false);
    }

    private static void runTest(String name, int[] nums, int target, boolean expected) {
        boolean actual = hasSubsetSum(nums, target);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | nums=%s, target=%d | expected=%b, actual=%b%n",
                status, name, Arrays.toString(nums), target, expected, actual);
    }
}
