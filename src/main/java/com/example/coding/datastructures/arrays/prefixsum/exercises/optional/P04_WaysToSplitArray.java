package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Number of Ways to Split Array (LeetCode 2270).
 *
 * Given a 0-indexed integer array nums of length n, nums
 * contains a valid split at index i (0 <= i < n - 1) if:
 * - The sum of the first i + 1 elements is greater than or equal to
 * the sum of the last n - i - 1 elements.
 * - There is at least one element to the right of i.
 * Return the number of valid splits in nums.
 *
 * Constraints:
 * - 2 <= nums.length <= 10^5
 * - -10^5 <= nums[i] <= 10^5 (watch for 32-bit overflow in sums)
 *
 * Examples:
 * Input: nums = [10, 4, -8, 7]
 * Output: 2
 * Explanation: Total sum is 13; split i=0 gives 10 >= 3 (valid), i=1 gives 14 >= -1 (valid), and i=2 gives 6 >= 7 (invalid), totaling 2 valid splits.
 *
 * Input: nums = [2, 3, 1, 0]
 * Output: 2
 * Explanation: Total sum is 6; split i=0 gives 2 >= 4 (invalid), i=1 gives 5 >= 1 (valid), and i=2 gives 6 >= 0 (valid), totaling 2 valid splits.
 *
 * Technique: Prefix vs Suffix sum comparison using total sum
 * (PrefixSum.md section: "Basic > Checking Equilibrium Index").
 */
public class P04_WaysToSplitArray {

    /**
     * Counts indices where prefix sum is at least the remaining suffix sum.
     *
     * @param nums the input integer array
     * @return number of valid split indices
     */
    public static int waysToSplitArray(int[] nums) {
        // TODO: Compute total sum (as long) and compare running leftSum against totalSum - leftSum.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("example 1", 2, waysToSplitArray(new int[]{10, 4, -8, 7}));
        check("example 2", 2, waysToSplitArray(new int[]{2, 3, 1, 0}));
        check("all negative length 2", 1, waysToSplitArray(new int[]{-1, -2}));
        check("large sums overflow check", 2, waysToSplitArray(new int[]{1_000_000_000, 1_000_000_000, -1_000_000_000}));
    }
}
