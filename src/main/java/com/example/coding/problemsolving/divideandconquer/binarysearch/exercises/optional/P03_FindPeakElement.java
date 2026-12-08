package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises.optional;

import java.util.Arrays;

/**
 * Find Peak Element.
 *
 * A peak element is an element that is strictly greater than its neighbors. Given a 0-indexed
 * integer array nums, find a peak element and return its index. If the array contains
 * multiple peaks, return the index to any of the peaks. You may imagine that
 * nums[-1] = nums[n] = -infinity. Your algorithm must run in O(log n) time.
 *
 * Constraints:
 * - 1 <= nums.length <= 1000
 * - -2^31 <= nums[i] <= 2^31 - 1
 * - nums[i] != nums[i + 1] for all valid i
 *
 * Examples:
 * Input: nums = [1, 2, 3, 1]
 * Output: 2
 * Explanation: nums[2] = 3 is strictly greater than both neighbors (nums[1] = 2 and nums[3] = 1).
 *
 * Input: nums = [1, 2, 1, 3, 5, 6, 4]
 * Output: 1 or 5
 * Explanation: Both index 1 (nums[1] = 2 > 1, 1) and index 5 (nums[5] = 6 > 5, 4) are strictly greater than their neighbors.
 *
 * Technique: Lower Bound Binary Search on Local Slope Predicate (nums[i] > nums[i + 1])
 * (see BinarySearch.md — section "Binary Search", "Find Peak Element").
 */
public class P03_FindPeakElement {

    public static int findPeakElement(int[] nums) {
        // TODO: implement binary search finding the first index where nums[i] > nums[i + 1]
        return -1;
    }

    public static void main(String[] args) {
        check("single peak", new int[]{1, 2, 3, 1}, 2);
        check("multiple peaks", new int[]{1, 2, 1, 3, 5, 6, 4}, 1, 5);
        check("single element", new int[]{1}, 0);
        check("decreasing two elements", new int[]{2, 1}, 0);
        check("increasing two elements", new int[]{1, 2}, 1);
        check("strictly increasing", new int[]{1, 2, 3, 4, 5}, 4);
    }

    private static void check(String name, int[] nums, int... validExpectedIndices) {
        int actual = findPeakElement(nums);
        boolean pass = false;
        for (int idx : validExpectedIndices) {
            if (actual == idx) {
                pass = true;
                break;
            }
        }
        System.out.printf("[%s] %s | expectedAnyOf=%s, actual=%d%n",
                pass ? "PASS" : "FAIL", name, Arrays.toString(validExpectedIndices), actual);
    }
}
