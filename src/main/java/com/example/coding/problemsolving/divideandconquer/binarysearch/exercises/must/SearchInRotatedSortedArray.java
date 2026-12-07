package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises.must;

/**
 * Search in Rotated Sorted Array.
 *
 * <p>There is an integer array {@code nums} sorted in ascending order (with distinct values) that
 * is possibly rotated at an unknown pivot index. Given the rotated array {@code nums} and an
 * integer {@code target}, return the index of {@code target} if it is in {@code nums}, or
 * {@code -1} if it is not in {@code nums}. Your algorithm must run in {@code O(log n)} time.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 5000}</li>
 *   <li>{@code -10^4 <= nums[i], target <= 10^4}</li>
 *   <li>All values of {@code nums} are unique</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 0
 *   Output: 4
 *   Explanation: Checking the rotated array [4, 5, 6, 7, 0, 1, 2], target 0 is located at index 4 (nums[4] = 0).
 *
 *   Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 3
 *   Output: -1
 *   Explanation: Neither sorted half ([4, 5, 6, 7] with values >= 4 nor [0, 1, 2] with values <= 2) contains 3, so -1 is returned.
 * </pre>
 *
 * <p>Technique: Binary Search on a Rotated Sorted Array (identifying the sorted half)
 * (see {@code BinarySearch.md} — section "Binary Search", rotated sorted array pattern in
 * "Find Minimum in Rotated Sorted Array").
 */
public class SearchInRotatedSortedArray {

    public static int search(int[] nums, int target) {
        // TODO: implement O(log n) binary search checking which half is sorted
        return -1;
    }

    public static void main(String[] args) {
        check("target in right half", new int[]{4, 5, 6, 7, 0, 1, 2}, 0, 4);
        check("target missing", new int[]{4, 5, 6, 7, 0, 1, 2}, 3, -1);
        check("single element missing", new int[]{1}, 0, -1);
        check("single element found", new int[]{1}, 1, 0);
        check("target at index 0", new int[]{5, 1, 3}, 5, 0);
        check("target at last index", new int[]{5, 1, 3}, 3, 2);
    }

    private static void check(String name, int[] nums, int target, int expected) {
        int actual = search(nums, target);
        boolean pass = actual == expected;
        System.out.printf("[%s] %s | expected=%d, actual=%d%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }
}
