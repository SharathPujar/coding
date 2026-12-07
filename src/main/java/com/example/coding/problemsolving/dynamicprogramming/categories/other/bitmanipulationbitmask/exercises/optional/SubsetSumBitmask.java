package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises.optional;

import java.util.Arrays;

/**
 * Subset Sum with Bitmask
 *
 * <p>Given an array of integers {@code nums} and an integer {@code target}, determine whether there
 * exists a subset of {@code nums} whose elements sum to {@code target}. An empty subset has sum
 * {@code 0}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 20}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [3, 34, 4, 12, 5, 2], target = 9
 * Output: true
 * Explanation: Subset [4, 5] (indices 2 and 4, bitmask 010100) sums to 4 + 5 = 9.
 *
 * Input: nums = [3, 34, 4, 12, 5, 2], target = 30
 * Output: false
 * Explanation: All elements are positive; excluding 34 leaves {3, 4, 12, 5, 2} with
 *              total sum 26 (below 30), while including 34 exceeds 30.
 * </pre>
 *
 * <p>Technique practised: Subset Enumeration with Bitmask
 * (see {@code BitManipulationBitmask.md} - "Subset Sum Problem with Bitmask").
 */
public class SubsetSumBitmask {

    public static boolean hasSubsetSum(int[] nums, int target) {
        // TODO: Iterate over all bitmasks [0, 1 << nums.length) and check if any subset sums to target.
        return false;
    }

    private static void runTest(String name, int[] nums, int target, boolean expected) {
        boolean actual = hasSubsetSum(nums, target);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | nums=%s, target=%d | expected=%b | actual=%b%n",
                status, name, Arrays.toString(nums), target, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Notes example true", new int[]{3, 34, 4, 12, 5, 2}, 9, true);
        runTest("Notes example false", new int[]{3, 34, 4, 12, 5, 2}, 30, false);
        runTest("Empty array target 0", new int[]{}, 0, true);
        runTest("Empty array nonzero target", new int[]{}, 5, false);
        runTest("All elements needed", new int[]{1, 2, 3}, 6, true);
        runTest("Negative numbers", new int[]{-2, 5, 3}, 3, true);
        runTest("Even elements odd target", new int[]{2, 4, 6}, 5, false);
    }
}
