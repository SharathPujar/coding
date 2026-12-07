package com.example.coding.datastructures.arrays.prefixsum.segmenttree.exercises;

/**
 * Longest Increasing Subsequence II
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, find the length of the
 * longest strictly increasing subsequence of {@code nums} such that the difference between
 * any two adjacent elements in the subsequence is at most {@code k}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 10^5}</li>
 *   <li>{@code 1 <= nums[i], k <= 10^5}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [4, 2, 1, 4, 3, 4, 5, 8, 15], k = 3
 * Output: 5   // Subsequence [1, 3, 4, 5, 8]
 *
 * Input:  nums = [7, 4, 5, 1, 8, 12, 4, 7], k = 5
 * Output: 4   // Subsequence [4, 5, 8, 12]
 * </pre>
 *
 * <p>Technique practised: Segment Tree — Concept (maximum range queries in O(log n)),
 * Process range query, and Updating a Value over the value domain (query max LIS length in
 * {@code [max(1, x - k), x - 1]}, then update position {@code x}; see {@code SegmentTree.md},
 * sections "Concept", "2. Process range query", and "3. Updating a Value").
 */
public class LongestIncreasingSubsequenceII {

    public static int lengthOfLIS(int[] nums, int k) {
        // TODO: Use a max segment tree over values to track the best LIS length ending at each value.
        return 0;
    }

    public static void main(String[] args) {
        runTest(
                "Standard example 1",
                new int[]{4, 2, 1, 4, 3, 4, 5, 8, 15},
                3,
                5
        );
        runTest(
                "Standard example 2",
                new int[]{7, 4, 5, 1, 8, 12, 4, 7},
                5,
                4
        );
        runTest(
                "Gap too large for k",
                new int[]{1, 5},
                1,
                1
        );
        runTest(
                "Duplicate values only",
                new int[]{3, 3, 3},
                2,
                1
        );
        runTest(
                "Single element",
                new int[]{10},
                3,
                1
        );
        runTest(
                "Empty array",
                new int[0],
                3,
                0
        );
    }

    private static void runTest(String name, int[] nums, int k, int expected) {
        int actual = lengthOfLIS(nums, k);
        boolean passed = expected == actual;
        System.out.printf("%s [%s]: expected=%d, actual=%d%n",
                passed ? "PASS" : "FAIL",
                name,
                expected,
                actual);
    }
}
