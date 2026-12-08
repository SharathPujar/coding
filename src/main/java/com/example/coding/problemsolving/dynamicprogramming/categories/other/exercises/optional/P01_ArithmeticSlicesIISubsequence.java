package com.example.coding.problemsolving.dynamicprogramming.categories.other.exercises.optional;

import java.util.Arrays;

/**
 * Arithmetic Slices II - Subsequence
 *
 * Given an integer array nums, return the number of all arithmetic subsequences of
 * nums. A sequence of numbers is arithmetic if it consists of at least three elements and
 * the difference between any two consecutive elements is the same.
 *
 * Constraints:
 * - 0 <= nums.length <= 1000
 * - -2^31 <= nums[i] <= 2^31 - 1
 *
 * Examples:
 * -
 * Input: nums = [2, 4, 6, 8, 10]
 * Output: 7
 * Explanation: Valid arithmetic subsequences of length >= 3 are [2, 4, 6], [4, 6, 8],
 * [6, 8, 10], [2, 4, 6, 8], [4, 6, 8, 10], [2, 4, 6, 8, 10] (diff 2) and [2, 6, 10] (diff 4),
 * totaling 7.
 *
 * -
 * Input: nums = [7, 7, 7, 7, 7]
 * Output: 16
 * Explanation: All elements are equal (diff 0), so every subsequence of length >= 3 is
 * arithmetic: C(5, 3) + C(5, 4) + C(5, 5) = 10 + 5 + 1 = 16.
 *
 * Technique: DP with data structures and tricks (Other.md: "DP with data structures and tricks" -
 * DP state stored in a per-index HashMap keyed by 64-bit difference).
 */
public class P01_ArithmeticSlicesIISubsequence {

    /**
     * Counts the total number of arithmetic subsequences of length at least 3 in nums.
     *
     * @param nums input integer array
     * @return number of arithmetic subsequences
     */
    public static int numberOfArithmeticSlices(int[] nums) {
        // TODO: Implement using DP with a Map<Long, Integer> per index to count weak arithmetic subsequences.
        return 0;
    }

    private static void check(String name, int[] nums, int expected) {
        int actual = numberOfArithmeticSlices(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | nums=%s | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }

    public static void main(String[] args) {
        check("increasing sequence", new int[]{2, 4, 6, 8, 10}, 7);
        check("all duplicates", new int[]{7, 7, 7, 7, 7}, 16);
        check("single triple", new int[]{1, 3, 5}, 1);
        check("too short", new int[]{1, 2}, 0);
        check("empty array", new int[]{}, 0);
        check("int overflow diff", new int[]{0, 2000000000, -294967296}, 0);
    }
}
