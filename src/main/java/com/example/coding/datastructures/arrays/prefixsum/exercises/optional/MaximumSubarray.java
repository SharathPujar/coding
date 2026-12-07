package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Maximum Subarray (LeetCode 53).
 *
 * <p>Given an integer array {@code nums}, find the contiguous non-empty
 * subarray (containing at least one number) which has the largest sum and
 * return its sum.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^5}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Output: 6
 * Explanation: Subarray [4, -1, 2, 1] (indices 3..6) achieves the largest sum: 4 - 1 + 2 + 1 = 6.
 *
 * Input: nums = [5, 4, -1, 7, 8]
 * Output: 23
 * Explanation: Taking the whole array [5, 4, -1, 7, 8] yields 5 + 4 - 1 + 7 + 8 = 23, since keeping -1 connects [5, 4] and [7, 8] for a higher total.
 * </pre>
 *
 * <p>Technique: Kadane's Algorithm (Prefix Sum / Dynamic Programming)
 * ({@code PrefixSum.md} section: "Applied > With Dynamic Programming > Kadane's Algorithm for Maximum Subarray Sum").
 */
public class MaximumSubarray {

    /**
     * Finds the maximum sum of any non-empty contiguous subarray.
     *
     * @param nums the input integer array
     * @return maximum subarray sum
     */
    public static int maxSubArray(int[] nums) {
        // TODO: Implement Kadane's algorithm tracking maxEndingHere and maxSoFar.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("mixed array", 6, maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        check("single element", 1, maxSubArray(new int[]{1}));
        check("mostly positive", 23, maxSubArray(new int[]{5, 4, -1, 7, 8}));
        check("all negative", -1, maxSubArray(new int[]{-5, -2, -8, -1}));
    }
}
