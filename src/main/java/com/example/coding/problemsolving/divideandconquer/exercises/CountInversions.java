package com.example.coding.problemsolving.divideandconquer.exercises;

import java.util.Arrays;

/**
 * Count Inversions in an Array.
 *
 * <p>Given an integer array {@code nums}, count the total number of inversions.
 * A pair of indices {@code (i, j)} forms an inversion if {@code i < j} and
 * {@code nums[i] > nums[j]}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 10^5}</li>
 *   <li>{@code -10^9 <= nums[i] <= 10^9}</li>
 *   <li>Target time complexity: {@code O(n log n)}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code nums = [2, 4, 1, 3, 5]} -> Output: {@code 3}
 *       (inversions are {@code (2, 1)}, {@code (4, 1)}, {@code (4, 3)})</li>
 *   <li>Input: {@code nums = [5, 4, 3, 2, 1]} -> Output: {@code 10}</li>
 * </ul>
 *
 * <p>Technique practised: Merge Sort combine step — counting split inversions while
 * merging two sorted halves
 * (see {@code DivideAndConquer.md}, section "Classic Problems -> 1. Merge Sort").
 */
public class CountInversions {

    /**
     * Counts the number of pairs {@code (i, j)} with {@code i < j} and {@code nums[i] > nums[j]}.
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
