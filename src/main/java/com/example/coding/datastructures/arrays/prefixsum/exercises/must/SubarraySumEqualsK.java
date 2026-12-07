package com.example.coding.datastructures.arrays.prefixsum.exercises.must;

/**
 * Subarray Sum Equals K (LeetCode 560).
 *
 * <p>Given an array of integers {@code nums} and an integer {@code k}, return
 * the total number of contiguous subarrays whose sum equals {@code k}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 2 * 10^4}</li>
 *   <li>{@code -1000 <= nums[i] <= 1000}</li>
 *   <li>{@code -10^7 <= k <= 10^7}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 1, 1], k = 2
 * Output: 2
 * Explanation: The two contiguous subarrays summing to 2 are [1, 1] at indices 0..1 and [1, 1] at indices 1..2.
 *
 * Input: nums = [1, 2, 3], k = 3
 * Output: 2
 * Explanation: The two contiguous subarrays summing to 3 are [1, 2] (indices 0..1) and [3] (index 2).
 * </pre>
 *
 * <p>Technique: Prefix Sum + HashMap (frequency counting)
 * ({@code PrefixSum.md} section: "Basic > With HashMaps > Finding Number of Subarrays with Sum Exactly K").
 */
public class SubarraySumEqualsK {

    /**
     * Counts contiguous subarrays whose elements sum to {@code k}.
     *
     * @param nums the input integer array
     * @param k    the target subarray sum
     * @return count of subarrays with sum equal to k
     */
    public static int subarraySum(int[] nums, int k) {
        // TODO: Track running prefix sum and store prefix sum frequencies in a HashMap (seeded with 0 -> 1).
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("all ones", 2, subarraySum(new int[]{1, 1, 1}, 2));
        check("increasing positive", 2, subarraySum(new int[]{1, 2, 3}, 3));
        check("negatives and zero", 3, subarraySum(new int[]{1, -1, 0}, 0));
        check("all zeros", 6, subarraySum(new int[]{0, 0, 0}, 0));
        check("no matching subarray", 0, subarraySum(new int[]{1, 2, 3}, 7));
    }
}
