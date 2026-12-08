package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises.must;

import java.util.Arrays;

/**
 * Find First and Last Position of Element in Sorted Array.
 *
 * Given an array of integers nums sorted in non-decreasing order, find the starting and
 * ending position of a given target value. If target is not found in the array,
 * return [-1, -1]. Your algorithm must run in O(log n) runtime complexity.
 *
 * Constraints:
 * - 0 <= nums.length <= 10^5
 * - -10^9 <= nums[i], target <= 10^9
 * - nums is a non-decreasing array
 *
 * Examples:
 * Input: nums = [5, 7, 7, 8, 8, 10], target = 8
 * Output: [3, 4]
 * Explanation: 8 first appears at index 3 (nums[3] = 8) and last appears at index 4 (nums[4] = 8).
 *
 * Input: nums = [5, 7, 7, 8, 8, 10], target = 6
 * Output: [-1, -1]
 * Explanation: 6 does not exist in nums (falls between nums[0] = 5 and nums[1] = 7), so [-1, -1] is returned.
 *
 * Technique: Lower Bound and Upper Bound Binary Search on Sorted Arrays
 * (see BinarySearch.md — section "Binary Search", lower bound arr[mid] >= target
 * and upper bound arr[mid] > target).
 */
public class P01_FindFirstAndLastPosition {

    public static int[] searchRange(int[] nums, int target) {
        // TODO: implement using lower-bound and upper-bound binary search
        return new int[0];
    }

    public static void main(String[] args) {
        check("multiple occurrences", new int[]{5, 7, 7, 8, 8, 10}, 8, new int[]{3, 4});
        check("target not found", new int[]{5, 7, 7, 8, 8, 10}, 6, new int[]{-1, -1});
        check("empty array", new int[]{}, 0, new int[]{-1, -1});
        check("single element match", new int[]{1}, 1, new int[]{0, 0});
        check("all elements match", new int[]{2, 2, 2, 2}, 2, new int[]{0, 3});
        check("target greater than all", new int[]{1, 3, 5, 7}, 10, new int[]{-1, -1});
    }

    private static void check(String name, int[] nums, int target, int[] expected) {
        int[] actual = searchRange(nums, target);
        boolean pass = Arrays.equals(expected, actual);
        System.out.printf("[%s] %s | expected=%s, actual=%s%n",
                pass ? "PASS" : "FAIL", name, Arrays.toString(expected), Arrays.toString(actual));
    }
}
