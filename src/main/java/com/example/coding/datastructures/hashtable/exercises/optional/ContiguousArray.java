package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * Contiguous Array.
 *
 * <p>Given a binary array {@code nums} containing only {@code 0} and {@code 1}, return the maximum
 * length of a contiguous subarray with an equal number of {@code 0} and {@code 1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= nums.length &lt;= 10^5</li>
 *   <li>nums[i] is either 0 or 1.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [0, 1]
 * Output: 2
 * Explanation: The whole array [0, 1] contains one 0 and one 1 (prefix sum with 0 as -1
 * returns to 0 at index 1), giving length 2.
 *
 * Input: nums = [0, 1, 0]
 * Output: 2
 * Explanation: Both [0, 1] (indices 0..1) and [1, 0] (indices 1..2) have one 0 and one 1
 * for length 2, while the full array is unbalanced (two 0s, one 1).
 * </pre>
 *
 * <p>Technique: 3. Prefix Sum + HashMap (HashTable.md).
 */
public class ContiguousArray {

    public static int findMaxLength(int[] nums) {
        // TODO: Treat 0 as -1 and store the earliest index of each prefix sum in a HashMap.
        return 0;
    }

    public static void main(String[] args) {
        check("pair", findMaxLength(new int[] {0, 1}), 2);
        check("three elements", findMaxLength(new int[] {0, 1, 0}), 2);
        check("balanced suffix", findMaxLength(new int[] {0, 1, 1, 1, 1, 1, 0, 0, 0}), 6);
        check("single element", findMaxLength(new int[] {0}), 0);
        check("empty array", findMaxLength(new int[0]), 0);
        check("mixed", findMaxLength(new int[] {0, 0, 1, 0, 0, 0, 1, 1}), 6);
    }

    private static void check(String name, int actual, int expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
