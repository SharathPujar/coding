package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises.must;

/**
 * Find Minimum in Rotated Sorted Array.
 *
 * Suppose an array of length n sorted in ascending order is rotated between 1
 * and n times. Given the sorted rotated array nums of unique elements, return the
 * minimum element of this array in O(log n) time.
 *
 * Constraints:
 * - 1 <= nums.length <= 5000
 * - -5000 <= nums[i] <= 5000
 * - All integers in nums are unique
 *
 * Examples:
 * Input: nums = [3, 4, 5, 1, 2]
 * Output: 1
 * Explanation: [1, 2, 3, 4, 5] was rotated 3 times; the drop from nums[2] = 5 to nums[3] = 1 marks the minimum 1.
 *
 * Input: nums = [4, 5, 6, 7, 0, 1, 2]
 * Output: 0
 * Explanation: [0, 1, 2, 4, 5, 6, 7] was rotated 4 times; the drop from nums[3] = 7 to nums[4] = 0 marks the minimum 0.
 *
 * Technique: Binary Search on a Rotated Sorted Array
 * (see BinarySearch.md — section "Binary Search", "Find Minimum in Rotated Sorted Array").
 */
public class P04_FindMinimumInRotatedSortedArray {

    public static int findMin(int[] nums) {
        // TODO: implement binary search comparing nums[mid] with the right boundary
        return Integer.MIN_VALUE;
    }

    public static void main(String[] args) {
        check("rotated 3 times", new int[]{3, 4, 5, 1, 2}, 1);
        check("rotated 4 times", new int[]{4, 5, 6, 7, 0, 1, 2}, 0);
        check("already sorted", new int[]{11, 13, 15, 17}, 11);
        check("single element", new int[]{1}, 1);
        check("two elements rotated", new int[]{2, 1}, 1);
        check("rotated once", new int[]{5, 1, 2, 3, 4}, 1);
    }

    private static void check(String name, int[] nums, int expected) {
        int actual = findMin(nums);
        boolean pass = actual == expected;
        System.out.printf("[%s] %s | expected=%d, actual=%d%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }
}
