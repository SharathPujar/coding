package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.must;

import java.util.Arrays;

/**
 * Partition Equal Subset Sum
 *
 * <p>Given a non-negative integer array {@code nums}, return {@code true} if you can partition
 * the array into two subsets such that the sum of the elements in both subsets is equal, or
 * {@code false} otherwise. Each element may be used at most once.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 200}</li>
 *   <li>{@code 1 <= nums[i] <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 5, 11, 5]
 * Output: true
 * Explanation: Total sum is 22; the array partitions into [1, 5, 5] and [11], each summing to 11.
 *
 * Input: nums = [1, 2, 3, 5]
 * Output: false
 * Explanation: Total sum is 11 (odd), so the array cannot be split into two subsets with equal integer sums.
 * </pre>
 *
 * <p>Technique: Partition Equal Subset Sum (see {@code Knapsack.md} section
 * "Partition Equal Subset Sum").
 */
public class PartitionEqualSubsetSum {

    public static boolean canPartition(int[] nums) {
        // TODO: implement using 0/1 subset sum DP targeting totalSum / 2 (when even)
        return false;
    }

    public static void main(String[] args) {
        runTest("Balanced partition exists", new int[]{1, 5, 11, 5}, true);
        runTest("Odd total sum", new int[]{1, 2, 3, 5}, false);
        runTest("Symmetric pairs", new int[]{2, 2, 1, 1}, true);
        runTest("Even total but unreachable half", new int[]{1, 2, 5}, false);
        runTest("Single element", new int[]{4}, false);
        runTest("Empty array", new int[]{}, true);
    }

    private static void runTest(String name, int[] nums, boolean expected) {
        boolean actual = canPartition(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | nums=%s | expected=%b, actual=%b%n",
                status, name, Arrays.toString(nums), expected, actual);
    }
}
