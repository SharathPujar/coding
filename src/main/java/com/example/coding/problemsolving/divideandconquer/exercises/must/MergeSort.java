package com.example.coding.problemsolving.divideandconquer.exercises.must;

import java.util.Arrays;

/**
 * Merge Sort.
 *
 * <p>Given an integer array {@code nums}, sort the array in ascending order using
 * the Merge Sort algorithm and return the sorted array.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 5 * 10^4}</li>
 *   <li>{@code -5 * 10^4 <= nums[i] <= 5 * 10^4}</li>
 *   <li>Target time complexity: {@code O(n log n)}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code nums = [5, 2, 3, 1]}<br>
 *       Output: {@code [1, 2, 3, 5]}<br>
 *       Explanation: Splitting into {@code [5, 2]} and {@code [3, 1]} and recursively sorting yields
 *       {@code [2, 5]} and {@code [1, 3]}; merging those two sorted halves gives {@code [1, 2, 3, 5]}.</li>
 *   <li>Input: {@code nums = [5, 1, 1, 2, 0, 0]}<br>
 *       Output: {@code [0, 0, 1, 1, 2, 5]}<br>
 *       Explanation: Splitting into {@code [5, 1, 1]} and {@code [2, 0, 0]} and recursively sorting
 *       yields {@code [1, 1, 5]} and {@code [0, 0, 2]}; merging them preserves duplicates and produces
 *       {@code [0, 0, 1, 1, 2, 5]}.</li>
 * </ul>
 *
 * <p>Technique practised: Merge Sort — recursively divide the array into two halves,
 * sort each half, and merge the two sorted halves
 * (see {@code DivideAndConquer.md}, section "Classic Problems -> 1. Merge Sort").
 */
public class MergeSort {

    /**
     * Sorts {@code nums} in ascending order using Merge Sort.
     *
     * @param nums input integer array
     * @return a new array (or sorted {@code nums}) in ascending order
     */
    public static int[] sortArray(int[] nums) {
        // TODO: implement merge sort (divide into halves, sort recursively, merge)
        return new int[0];
    }

    private static void check(String name, int[] nums, int[] expected) {
        int[] copy = Arrays.copyOf(nums, nums.length);
        int[] actual = sortArray(copy);
        String status = Arrays.equals(actual, expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | input=%s | expected=%s | actual=%s%n",
                status, name, Arrays.toString(nums), Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("basic unsorted", new int[]{5, 2, 3, 1}, new int[]{1, 2, 3, 5});
        check("with duplicates", new int[]{5, 1, 1, 2, 0, 0}, new int[]{0, 0, 1, 1, 2, 5});
        check("empty array", new int[]{}, new int[]{});
        check("single element", new int[]{42}, new int[]{42});
        check("reverse sorted", new int[]{5, 4, 3, 2, 1}, new int[]{1, 2, 3, 4, 5});
        check("negatives and duplicates", new int[]{-3, 0, -1, 4, -3}, new int[]{-3, -3, -1, 0, 4});
    }
}
