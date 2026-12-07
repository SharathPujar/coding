package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises.optional;

import java.util.Arrays;

/**
 * Partition Equal Subset Sum
 *
 * <p>Given an integer array {@code nums} of positive integers, return {@code true} if you can
 * partition the array into two subsets such that the sum of the elements in both subsets is equal,
 * or {@code false} otherwise.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 200}</li>
 *   <li>{@code 1 <= nums[i] <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 5, 11, 5]
 * Output: true
 * Explanation: Total sum is 22 (target 11 per subset); the array splits into
 *              [1, 5, 5] (sum 11) and [11] (sum 11).
 *
 * Input: nums = [1, 2, 3, 5]
 * Output: false
 * Explanation: Total sum is 1 + 2 + 3 + 5 = 11, which is odd, so the array cannot
 *              be partitioned into two subsets of equal integer sum.
 * </pre>
 *
 * <p>Technique practised: Bitset / Shift-OR Bitmask DP ({@code dp |= (dp << num)}, using
 * {@code BigInteger} or a {@code long[]} bitset for sums exceeding 31)
 * (see {@code BitManipulationBitmask.md} - "Partition Equal Subset Sum - Bitmask DP").
 */
public class PartitionEqualSubsetSum {

    public static boolean canPartition(int[] nums) {
        // TODO: Implement using shift-OR bitmask DP (note: totalSum/2 can exceed 31, so use BigInteger or long[]).
        return false;
    }

    private static void runTest(String name, int[] nums, boolean expected) {
        boolean actual = canPartition(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | nums=%s | expected=%b | actual=%b%n",
                status, name, Arrays.toString(nums), expected, actual);
    }

    public static void main(String[] args) {
        runTest("Notes example", new int[]{1, 5, 11, 5}, true);
        runTest("Odd total sum", new int[]{1, 2, 3, 5}, false);
        runTest("Even total sum impossible", new int[]{1, 2, 5}, false);
        runTest("Equal pairs", new int[]{2, 2, 1, 1}, true);
        runTest("Single element", new int[]{1}, false);
        runTest("Large values beyond 32-bit mask", new int[]{100, 100}, true);
    }
}
