package com.example.coding.datastructures.arrays.prefixsum.exercises.must;

/**
 * Contiguous Array (LeetCode 525).
 *
 * Given a binary array nums, return the maximum length of a
 * contiguous subarray with an equal number of 0 and 1.
 *
 * Constraints:
 * - 1 <= nums.length <= 10^5
 * - nums[i] is either 0 or 1
 *
 * Examples:
 * Input: nums = [0, 1]
 * Output: 2
 * Explanation: The whole array [0, 1] (indices 0..1) contains one 0 and one 1, giving length 2.
 *
 * Input: nums = [0, 1, 0]
 * Output: 2
 * Explanation: Both [0, 1] (indices 0..1) and [1, 0] (indices 1..2) have one 0 and one 1 for max length 2; the full array is unbalanced.
 *
 * Technique: Prefix Sum + HashMap (transform 0 to -1, find max length with sum 0)
 * (PrefixSum.md section: "Basic > With HashMaps > Maximum length Subarray sum equals k").
 */
public class P04_ContiguousArray {

    /**
     * Returns the maximum length of a subarray containing equal counts of 0 and 1.
     *
     * @param nums binary array of 0s and 1s
     * @return maximum balanced subarray length
     */
    public static int findMaxLength(int[] nums) {
        // TODO: Replace 0 with -1 in the running balance and store earliest index of each balance in a HashMap.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("pair [0,1]", 2, findMaxLength(new int[]{0, 1}));
        check("three elements", 2, findMaxLength(new int[]{0, 1, 0}));
        check("balanced suffix of length 6", 6, findMaxLength(new int[]{0, 1, 1, 1, 1, 1, 0, 0, 0}));
        check("all ones", 0, findMaxLength(new int[]{1, 1, 1}));
        check("single zero", 0, findMaxLength(new int[]{0}));
    }
}
