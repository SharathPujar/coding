package com.example.coding.problemsolving.divideandconquer.exercises.optional;

import java.util.Arrays;

/**
 * Search in Rotated Sorted Array.
 *
 * There is an integer array nums sorted in ascending order (with distinct values)
 * that was possibly rotated at an unknown pivot index k. Given the rotated array
 * nums and an integer target, return the index of target if it is
 * in nums, or -1 if it is not in nums.
 *
 * Constraints:
 * - 0 <= nums.length <= 5000
 * - All values of nums are unique
 * - Target time complexity: O(log n)
 *
 * Examples:
 * - Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 0
 * Output: 4
 * Explanation: At mid = 3 (nums[3] = 7), the left half [4, 5, 6, 7] is
 * sorted and excludes 0, so the search narrows to [0, 1, 2] (lo = 4, hi = 6),
 * then checks mid = 5 (1) and locates 0 at index 4.
 * - Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 3
 * Output: -1
 * Explanation: 3 is not in nums; at mid = 3 (7), 3 falls
 * outside sorted left [4, 5, 6, 7], and checking [0, 1, 2] at mid = 5
 * (1) and mid = 6 (2) exhausts the range and returns -1.
 *
 * Technique practised: Binary Search — repeatedly halve the search space by checking
 * which half around the midpoint is sorted and whether the target lies within it
 * (see DivideAndConquer.md, section "Classic Problems -> 3. Binary Search").
 */
public class P02_SearchInRotatedSortedArray {

    /**
     * Searches for target in a rotated sorted array with distinct elements.
     *
     * @param nums   rotated sorted array of distinct integers
     * @param target value to locate
     * @return index of target, or -1 if not found
     */
    public static int search(int[] nums, int target) {
        // TODO: implement modified binary search on rotated sorted array
        return -1;
    }

    private static void check(String name, int[] nums, int target, int expected) {
        int actual = search(nums, target);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | nums=%s, target=%d | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums), target, expected, actual);
    }

    public static void main(String[] args) {
        check("target in right half", new int[]{4, 5, 6, 7, 0, 1, 2}, 0, 4);
        check("target missing", new int[]{4, 5, 6, 7, 0, 1, 2}, 3, -1);
        check("single element miss", new int[]{1}, 0, -1);
        check("single element hit", new int[]{1}, 1, 0);
        check("empty array", new int[]{}, 5, -1);
        check("unrotated array", new int[]{1, 2, 3, 4, 5}, 4, 3);
        check("target at start", new int[]{5, 1, 3}, 5, 0);
    }
}
