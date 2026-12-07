package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * Subarray Sum Equals K.
 *
 * <p>Given an array of integers {@code nums} and an integer {@code k}, return the total number of
 * contiguous subarrays whose sum equals {@code k}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= nums.length &lt;= 2 * 10^4</li>
 *   <li>-1000 &lt;= nums[i] &lt;= 1000</li>
 *   <li>-10^7 &lt;= k &lt;= 10^7</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 1, 1], k = 2
 * Output: 2
 * Explanation: Two contiguous subarrays sum to 2: [1, 1] at indices 0..1 and [1, 1] at
 * indices 1..2 (prefix sums: 0, 1, 2, 3).
 *
 * Input: nums = [1, 2, 3], k = 3
 * Output: 2
 * Explanation: Two contiguous subarrays sum to 3: [1, 2] (indices 0..1) and [3] (index 2)
 * (prefix sums: 0, 1, 3, 6).
 * </pre>
 *
 * <p>Technique: 3. Prefix Sum + HashMap (HashTable.md).
 */
public class SubarraySumEqualsK {

    public static int subarraySum(int[] nums, int k) {
        // TODO: Track prefix sum frequencies (seeded with 0 -> 1) and add counts of (sum - k).
        return 0;
    }

    public static void main(String[] args) {
        check("ones", subarraySum(new int[] {1, 1, 1}, 2), 2);
        check("increasing", subarraySum(new int[] {1, 2, 3}, 3), 2);
        check("negatives and zero", subarraySum(new int[] {1, -1, 0}, 0), 3);
        check("empty array", subarraySum(new int[0], 0), 0);
        check("multiple overlaps", subarraySum(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7), 4);
    }

    private static void check(String name, int actual, int expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
