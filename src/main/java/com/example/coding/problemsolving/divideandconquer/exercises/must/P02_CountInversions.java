package com.example.coding.problemsolving.divideandconquer.exercises.must;

import java.util.Arrays;

/**
 * Count Inversions in an Array.
 *
 * Given an integer array nums, count the total number of inversions.
 * A pair of indices (i, j) forms an inversion if i < j and
 * nums[i] > nums[j].
 *
 * Constraints:
 * - 0 <= nums.length <= 10^5
 * - -10^9 <= nums[i] <= 10^9
 * - Target time complexity: O(n log n)
 *
 * Examples:
 * - Input: nums = [2, 4, 1, 3, 5]
 * Output: 3
 * Explanation: The pairs (i, j) with i < j and nums[i] > nums[j] are
 * indices (0, 2) (2 > 1), (1, 2) (4 > 1), and (1, 3)
 * (4 > 3), giving 3 inversions.
 * - Input: nums = [5, 4, 3, 2, 1]
 * Output: 10
 * Explanation: The array is strictly decreasing, so every pair (i, j) with i < j
 * is an inversion: 4 pairs starting with 5, 3 with 4, 2
 * with 3, and 1 with 2 (5 * 4 / 2 = 10 total).
 *
 * Technique practised: Merge Sort combine step — counting split inversions while
 * merging two sorted halves
 * (see DivideAndConquer.md, section "Classic Problems -> 1. Merge Sort").
 */
public class P02_CountInversions {

    /**
     * Counts the number of pairs (i, j) with i < j and nums[i] > nums[j].
     *
     * @param nums input integer array
     * @return total number of inversions
     */
    public static long countInversions(int[] nums) {
        // TODO: implement using modified merge sort to count split inversions during merge
        return 0L;
    }

    private static void check(String name, int[] nums, long expected) {
        int[] copy = Arrays.copyOf(nums, nums.length);
        long actual = countInversions(copy);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | input=%s | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), expected, actual);
    }

    public static void main(String[] args) {
        check("standard array", new int[]{2, 4, 1, 3, 5}, 3L);
        check("already sorted", new int[]{1, 2, 3, 4, 5}, 0L);
        check("reverse sorted", new int[]{5, 4, 3, 2, 1}, 10L);
        check("empty array", new int[]{}, 0L);
        check("single element", new int[]{7}, 0L);
        check("with duplicates", new int[]{3, 3, 1, 2}, 4L);
    }
}
