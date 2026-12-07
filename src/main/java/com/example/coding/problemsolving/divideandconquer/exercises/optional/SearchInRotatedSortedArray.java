package com.example.coding.problemsolving.divideandconquer.exercises.optional;

import java.util.Arrays;

/**
 * Search in Rotated Sorted Array.
 *
 * <p>There is an integer array {@code nums} sorted in ascending order (with distinct values)
 * that was possibly rotated at an unknown pivot index {@code k}. Given the rotated array
 * {@code nums} and an integer {@code target}, return the index of {@code target} if it is
 * in {@code nums}, or {@code -1} if it is not in {@code nums}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 5000}</li>
 *   <li>All values of {@code nums} are unique</li>
 *   <li>Target time complexity: {@code O(log n)}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: {@code nums = [4, 5, 6, 7, 0, 1, 2], target = 0}<br>
 *       Output: {@code 4}<br>
 *       Explanation: At {@code mid = 3} ({@code nums[3] = 7}), the left half {@code [4, 5, 6, 7]} is
 *       sorted and excludes {@code 0}, so the search narrows to {@code [0, 1, 2]} ({@code lo = 4, hi = 6}),
 *       then checks {@code mid = 5} ({@code 1}) and locates {@code 0} at index {@code 4}.</li>
 *   <li>Input: {@code nums = [4, 5, 6, 7, 0, 1, 2], target = 3}<br>
 *       Output: {@code -1}<br>
 *       Explanation: {@code 3} is not in {@code nums}; at {@code mid = 3} ({@code 7}), {@code 3} falls
 *       outside sorted left {@code [4, 5, 6, 7]}, and checking {@code [0, 1, 2]} at {@code mid = 5}
 *       ({@code 1}) and {@code mid = 6} ({@code 2}) exhausts the range and returns {@code -1}.</li>
 * </ul>
 *
 * <p>Technique practised: Binary Search — repeatedly halve the search space by checking
 * which half around the midpoint is sorted and whether the target lies within it
 * (see {@code DivideAndConquer.md}, section "Classic Problems -> 3. Binary Search").
 */
public class SearchInRotatedSortedArray {

    /**
     * Searches for {@code target} in a rotated sorted array with distinct elements.
     *
     * @param nums   rotated sorted array of distinct integers
     * @param target value to locate
     * @return index of {@code target}, or {@code -1} if not found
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
