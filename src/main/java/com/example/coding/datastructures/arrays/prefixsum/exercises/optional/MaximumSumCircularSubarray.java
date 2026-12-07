package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Maximum Sum Circular Subarray (LeetCode 918).
 *
 * <p>Given a circular integer array {@code nums} of length {@code n}, return
 * the maximum possible sum of a non-empty subarray of {@code nums}. A circular
 * array means the end of the array connects to the beginning of the array, and
 * each element may only be included at most once in a subarray.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 3 * 10^4}</li>
 *   <li>{@code -3 * 10^4 <= nums[i] <= 3 * 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, -2, 3, -2]
 * Output: 3
 * Explanation: The non-wrapping subarray [3] (index 2) sums to 3; wrapping subarrays include a -2 and at best yield totalSum - minSubarray = 0 - (-2) = 2.
 *
 * Input: nums = [5, -3, 5]
 * Output: 10
 * Explanation: Wrapping from index 2 to index 0 gives [5, 5] with sum 5 + 5 = 10 (equivalently totalSum 7 - minSubarray (-3) = 10).
 * </pre>
 *
 * <p>Technique: Kadane's Algorithm + Total Prefix Sum complement ({@code totalSum - minSubarray})
 * ({@code PrefixSum.md} section: "Applied > With Dynamic Programming > Kadane's Algorithm for Maximum Subarray Sum").
 */
public class MaximumSumCircularSubarray {

    /**
     * Finds the maximum non-empty subarray sum in a circular array.
     *
     * @param nums the circular integer array
     * @return maximum circular subarray sum
     */
    public static int maxSubarraySumCircular(int[] nums) {
        // TODO: Compute maxKadane, minKadane, and totalSum; handle the all-negative edge case when maxKadane < 0.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("non-wrapping max", 3, maxSubarraySumCircular(new int[]{1, -2, 3, -2}));
        check("wrapping max", 10, maxSubarraySumCircular(new int[]{5, -3, 5}));
        check("all negative elements", -2, maxSubarraySumCircular(new int[]{-3, -2, -3}));
        check("wrapping with mixed values", 4, maxSubarraySumCircular(new int[]{3, -1, 2, -1}));
    }
}
