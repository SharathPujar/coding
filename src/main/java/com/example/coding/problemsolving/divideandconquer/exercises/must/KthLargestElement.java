package com.example.coding.problemsolving.divideandconquer.exercises.must;

import java.util.Arrays;

/**
 * Kth Largest Element in an Array (Quickselect).
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, return the
 * {@code k}th largest element in the array. Note that it is the {@code k}th largest
 * element in sorted order, not the {@code k}th distinct element.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= k <= nums.length <= 10^5}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 *   <li>Target average time complexity: {@code O(n)} via Quickselect partitioning</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code nums = [3, 2, 1, 5, 6, 4], k = 2}<br>
 *       Output: {@code 5}<br>
 *       Explanation: Sorted in descending order, the array is {@code [6, 5, 4, 3, 2, 1]}; the 1st
 *       largest element is {@code 6} and the 2nd largest ({@code k = 2}) is {@code 5}.</li>
 *   <li>Input: {@code nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4}<br>
 *       Output: {@code 4}<br>
 *       Explanation: Sorted in descending order (counting duplicates), the array is
 *       {@code [6, 5, 5, 4, 3, 3, 2, 2, 1]}; the 1st–3rd largest are {@code 6, 5, 5}, so the 4th
 *       largest ({@code k = 4}) is {@code 4}.</li>
 * </ul>
 *
 * <p>Technique practised: Quick Sort / Quickselect partitioning — partition around a pivot
 * and recurse only into the subarray containing the target rank
 * (see {@code DivideAndConquer.md}, section "Classic Problems -> 2. Quick Sort").
 */
public class KthLargestElement {

    /**
     * Finds the {@code k}th largest element in {@code nums} (1-indexed).
     *
     * @param nums input integer array
     * @param k    1-based rank from largest ({@code 1 <= k <= nums.length})
     * @return the {@code k}th largest element
     */
    public static int findKthLargest(int[] nums, int k) {
        // TODO: implement Quickselect using pivot partitioning
        return 0;
    }

    private static void check(String name, int[] nums, int k, int expected) {
        int[] copy = Arrays.copyOf(nums, nums.length);
        int actual = findKthLargest(copy, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | nums=%s, k=%d | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), k, expected, actual);
    }

    public static void main(String[] args) {
        check("standard case", new int[]{3, 2, 1, 5, 6, 4}, 2, 5);
        check("with duplicates", new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4, 4);
        check("single element", new int[]{1}, 1, 1);
        check("all negative", new int[]{-1, -5, -2, -3}, 1, -1);
        check("all equal", new int[]{7, 7, 7, 7}, 3, 7);
    }
}
