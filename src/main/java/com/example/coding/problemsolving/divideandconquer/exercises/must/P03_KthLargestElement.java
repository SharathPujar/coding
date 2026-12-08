package com.example.coding.problemsolving.divideandconquer.exercises.must;

import java.util.Arrays;

/**
 * Kth Largest Element in an Array (Quickselect).
 *
 * Given an integer array nums and an integer k, return the
 * kth largest element in the array. Note that it is the kth largest
 * element in sorted order, not the kth distinct element.
 *
 * Constraints:
 * - 1 <= k <= nums.length <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 * - Target average time complexity: O(n) via Quickselect partitioning
 *
 * Examples:
 * - Input: nums = [3, 2, 1, 5, 6, 4], k = 2
 * Output: 5
 * Explanation: Sorted in descending order, the array is [6, 5, 4, 3, 2, 1]; the 1st
 * largest element is 6 and the 2nd largest (k = 2) is 5.
 * - Input: nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4
 * Output: 4
 * Explanation: Sorted in descending order (counting duplicates), the array is
 * [6, 5, 5, 4, 3, 3, 2, 2, 1]; the 1st–3rd largest are 6, 5, 5, so the 4th
 * largest (k = 4) is 4.
 *
 * Technique practised: Quick Sort / Quickselect partitioning — partition around a pivot
 * and recurse only into the subarray containing the target rank
 * (see DivideAndConquer.md, section "Classic Problems -> 2. Quick Sort").
 */
public class P03_KthLargestElement {

    /**
     * Finds the kth largest element in nums (1-indexed).
     *
     * @param nums input integer array
     * @param k    1-based rank from largest (1 <= k <= nums.length)
     * @return the kth largest element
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
