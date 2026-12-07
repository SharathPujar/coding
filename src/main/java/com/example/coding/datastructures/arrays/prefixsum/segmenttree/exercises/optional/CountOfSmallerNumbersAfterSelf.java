package com.example.coding.datastructures.arrays.prefixsum.segmenttree.exercises.optional;

import java.util.Arrays;

/**
 * Count of Smaller Numbers After Self
 *
 * <p>Given an integer array {@code nums}, return an integer array {@code counts} where
 * {@code counts[i]} is the number of smaller elements to the right of {@code nums[i]}
 * (i.e., indices {@code j > i} with {@code nums[j] < nums[i]}).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 10^5}</li>
 *   <li>{@code -10^4 <= nums[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [5, 2, 6, 1]
 * Output: [2, 1, 1, 0]
 * Explanation: To the right of 5 (idx 0) are 2 and 1 (2 smaller); to the right of 2 (idx 1) is 1 (1 smaller);
 *              to the right of 6 (idx 2) is 1 (1 smaller); 1 (idx 3) has no elements to its right (0 smaller).
 *
 * Input:  nums = [2, 0, 1, 2, 0]
 * Output: [3, 0, 1, 1, 0]
 * Explanation: To the right of idx 0 (2) are [0, 1, 0] (3 smaller, equal 2 excluded); idx 1 (0) has none (0);
 *              idx 2 (1) has [0] (1); idx 3 (2) has [0] (1); idx 4 (0) has no elements to its right (0).
 * </pre>
 *
 * <p>Technique practised: Segment Tree — Process range query and Updating a Value on a
 * coordinate-compressed frequency tree (traverse right-to-left, query prefix sum
 * {@code [0, rank - 1]}, then point-update {@code rank} by {@code +1}; see {@code SegmentTree.md},
 * sections "2. Process range query" and "3. Updating a Value").
 */
public class CountOfSmallerNumbersAfterSelf {

    public static int[] countSmaller(int[] nums) {
        // TODO: Coordinate-compress nums and use a sum segment tree to count smaller elements to the right.
        return new int[0];
    }

    public static void main(String[] args) {
        runTest(
                "Classic example",
                new int[]{5, 2, 6, 1},
                new int[]{2, 1, 1, 0}
        );
        runTest(
                "Mixed with duplicates",
                new int[]{2, 0, 1, 2, 0},
                new int[]{3, 0, 1, 1, 0}
        );
        runTest(
                "Strictly decreasing",
                new int[]{4, 3, 2, 1},
                new int[]{3, 2, 1, 0}
        );
        runTest(
                "Strictly increasing",
                new int[]{1, 2, 3, 4},
                new int[]{0, 0, 0, 0}
        );
        runTest(
                "All equal negative values",
                new int[]{-1, -1},
                new int[]{0, 0}
        );
        runTest(
                "Single element",
                new int[]{-1},
                new int[]{0}
        );
        runTest(
                "Empty array",
                new int[0],
                new int[0]
        );
    }

    private static void runTest(String name, int[] nums, int[] expected) {
        int[] actual = countSmaller(nums);
        boolean passed = Arrays.equals(expected, actual);
        System.out.printf("%s [%s]: expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL",
                name,
                Arrays.toString(expected),
                Arrays.toString(actual));
    }
}
