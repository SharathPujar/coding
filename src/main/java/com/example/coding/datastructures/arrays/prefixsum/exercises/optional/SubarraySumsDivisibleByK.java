package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Subarray Sums Divisible by K (LeetCode 974).
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, return the
 * number of non-empty contiguous subarrays that have a sum divisible by {@code k}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 3 * 10^4}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 *   <li>{@code 2 <= k <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [4, 5, 0, -2, -3, 1], k = 5
 * Output: 7
 * Explanation: Seven subarrays have sums divisible by 5: [4,5,0,-2,-3,1] (5), [5] (5), [5,0] (5), [5,0,-2,-3] (0), [0] (0), [0,-2,-3] (-5), and [-2,-3] (-5).
 *
 * Input: nums = [5], k = 9
 * Output: 0
 * Explanation: The only non-empty subarray is [5], whose sum 5 is not divisible by 9.
 * </pre>
 *
 * <p>Technique: Prefix Sum Modulo Remainder + HashMap
 * ({@code PrefixSum.md} section: "Basic > With HashMaps > Subarray sums divisible by k").
 */
public class SubarraySumsDivisibleByK {

    /**
     * Counts non-empty subarrays whose sum is divisible by {@code k}.
     *
     * @param nums the input integer array
     * @param k    the divisor
     * @return number of subarrays with sum divisible by k
     */
    public static int subarraysDivByK(int[] nums, int k) {
        // TODO: Count normalized positive prefix sum remainders ((sum % k + k) % k) in a HashMap.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("classic example", 7, subarraysDivByK(new int[]{4, 5, 0, -2, -3, 1}, 5));
        check("single non-divisible element", 0, subarraysDivByK(new int[]{5}, 9));
        check("negative remainder normalization", 2, subarraysDivByK(new int[]{-1, 2, 9}, 2));
        check("all multiples of k", 6, subarraysDivByK(new int[]{3, 6, -3}, 3));
    }
}
