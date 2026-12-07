package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Minimum Operations to Reduce X to Zero (LeetCode 1658).
 *
 * <p>You are given an integer array {@code nums} and an integer {@code x}. In
 * one operation, you can either remove the leftmost or the rightmost element
 * from the array {@code nums} and subtract its value from {@code x}. Note that
 * this modifies the array for future operations. Return the minimum number of
 * operations to reduce {@code x} to exactly {@code 0} if it is possible,
 * otherwise return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^5}</li>
 *   <li>{@code 1 <= nums[i] <= 10^4}</li>
 *   <li>{@code 1 <= x <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 1, 4, 2, 3], x = 5
 * Output: 2
 * Explanation: Removing [2, 3] from the right takes 2 operations and reduces x by 2 + 3 = 5, leaving middle subarray [1, 1, 4] of sum 6.
 *
 * Input: nums = [5, 6, 7, 8, 9], x = 4
 * Output: -1
 * Explanation: Every element is >= 5 > x = 4, so even a single removal from either end overshoots 0.
 * </pre>
 *
 * <p>Technique: Reframing outer removals as longest middle subarray with target sum {@code totalSum - x}
 * ({@code PrefixSum.md} section: "Basic > Minimum Operations to Reduce X to Zero").
 */
public class MinOperationsToReduceXToZero {

    /**
     * Returns the minimum number of edge removals to reduce {@code x} to zero.
     *
     * @param nums positive integer array
     * @param x    target sum to remove from the ends
     * @return minimum operations, or -1 if impossible
     */
    public static int minOperations(int[] nums, int x) {
        // TODO: Find the longest contiguous middle subarray summing to (totalSum - x), then return n - maxLength.
        return -1;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("remove from right", 2, minOperations(new int[]{1, 1, 4, 2, 3}, 5));
        check("impossible small x", -1, minOperations(new int[]{5, 6, 7, 8, 9}, 4));
        check("remove from both ends", 5, minOperations(new int[]{3, 2, 20, 1, 1, 3}, 10));
        check("remove entire array", 3, minOperations(new int[]{1, 2, 3}, 6));
        check("x exceeds total sum", -1, minOperations(new int[]{1, 2}, 10));
    }
}
