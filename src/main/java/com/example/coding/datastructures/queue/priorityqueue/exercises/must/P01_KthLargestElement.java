package com.example.coding.datastructures.queue.priorityqueue.exercises.must;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Kth Largest Element in an Array.
 *
 * Given an integer array nums and an integer k, return the k-th largest
 * element in the array. Note that it is the k-th largest element in sorted order, not the
 * k-th distinct element.
 *
 * Constraints:
 * - 1 <= k <= nums.length <= 10^5
 * - -10^4 <= nums[i] <= 10^4
 *
 * Examples:
 * Input: nums = [3, 2, 1, 5, 6, 4], k = 2
 * Output: 5
 * Explanation: Sorted in descending order, the array is [6, 5, 4, 3, 2, 1]; the 2nd largest
 * element (k=2) is 5.
 *
 * Input: nums = [3, 2, 3, 1, 2, 4, 5, 5, 6], k = 4
 * Output: 4
 * Explanation: Sorted in descending order with duplicates counted, the array is
 * [6, 5, 5, 4, 3, 3, 2, 2, 1]; the 4th largest element is 4.
 *
 * Technique: Top K (PriorityQueue.md -> Patterns -> Top K) using a min-heap of size k.
 */
public class P01_KthLargestElement {

    public static int findKthLargest(int[] nums, int k) {
        // TODO: Maintain a min-heap (PriorityQueue) of size k so the root holds the kth largest element.
        return 0;
    }

    private static void verify(String name, int[] nums, int k, int expected) {
        int actual = findKthLargest(Arrays.copyOf(nums, nums.length), k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        verify("standard example", new int[]{3, 2, 1, 5, 6, 4}, 2, 5);
        verify("duplicates present", new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4, 4);
        verify("single element", new int[]{1}, 1, 1);
        verify("all negative numbers", new int[]{-1, -5, -2, -3}, 2, -2);
        verify("all equal elements", new int[]{7, 7, 7, 7}, 3, 7);
    }
}
