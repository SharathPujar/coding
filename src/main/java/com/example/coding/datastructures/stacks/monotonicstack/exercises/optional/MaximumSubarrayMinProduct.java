package com.example.coding.datastructures.stacks.monotonicstack.exercises.optional;

/**
 * Maximum Subarray Min-Product
 *
 * <p>The min-product of an array is equal to the minimum value in the array multiplied by the
 * array's sum. Given an array of positive integers {@code nums}, return the maximum min-product
 * of any non-empty subarray of {@code nums}. Since the answer may be large, return it modulo
 * {@code 10^9 + 7}. Note that the min-product should be maximized before taking the modulo.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^5}</li>
 *   <li>{@code 1 <= nums[i] <= 10^7}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 2, 3, 2]
 * Output: 14
 * Explanation: Subarray [2, 3, 2] (indices 1..3) has min 2 and sum 2 + 3 + 2 = 7, giving 2 * 7 = 14,
 *              beating [1, 2, 3, 2] (1 * 8 = 8) and [3] (3 * 3 = 9).
 *
 * Input: nums = [2, 3, 3, 1, 2]
 * Output: 18
 * Explanation: Subarray [3, 3] (indices 1..2) has min 3 and sum 3 + 3 = 6, giving 3 * 6 = 18,
 *              beating [2, 3, 3] (2 * 8 = 16) and the full array (1 * 11 = 11).
 * </pre>
 *
 * <p>Technique: Monotonic Increasing Stack + Prefix Sum — find nearest smaller element bounds
 * to the left and right of each element, then query the subarray sum in O(1) via prefix sums
 * (see MonotonicStack.md section: "Patterns > with Prefix Sum").
 */
public class MaximumSubarrayMinProduct {

    /**
     * Finds the maximum min-product among all non-empty subarrays, modulo 10^9 + 7.
     *
     * @param nums array of positive integers
     * @return maximum min-product modulo 1_000_000_007
     */
    public static int maxSumMinProduct(int[] nums) {
        // TODO: Implement using a monotonic increasing stack for bounds and prefix sums for range sums.
        return 0;
    }

    private static void check(String name, int actual, int expected) {
        boolean pass = actual == expected;
        System.out.printf("%s: %s (expected=%d, actual=%d)%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        check("example 1", maxSumMinProduct(new int[]{1, 2, 3, 2}), 14);
        check("example 2", maxSumMinProduct(new int[]{2, 3, 3, 1, 2}), 18);
        check("example 3", maxSumMinProduct(new int[]{3, 1, 5, 6, 4, 2}), 60);
        check("single element", maxSumMinProduct(new int[]{5}), 25);
        check("large product modulo", maxSumMinProduct(new int[]{100_000, 100_000, 100_000}), 999_999_797);
    }
}
