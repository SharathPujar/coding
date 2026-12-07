package com.example.coding.datastructures.arrays.prefixsum.segmenttree.exercises.optional;

import java.util.Arrays;

/**
 * Range Sum Query - Mutable
 *
 * <p>Given an integer array {@code nums} and a sequence of {@code operations}, process each
 * operation in order:
 * <ul>
 *   <li>{@code {0, index, val}}: update {@code nums[index]} to {@code val}.</li>
 *   <li>{@code {1, left, right}}: compute the sum of elements {@code nums[left..right]} inclusive.</li>
 * </ul>
 * Return an array containing the results of all type-{@code 1} query operations in order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 3 * 10^4}</li>
 *   <li>{@code -100 <= nums[i], val <= 100}</li>
 *   <li>{@code 0 <= index < nums.length}</li>
 *   <li>{@code 0 <= left <= right < nums.length}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [1, 3, 5], operations = [[1, 0, 2], [0, 1, 2], [1, 0, 2]]
 * Output: [9, 8]
 * Explanation: Query [0..2] -> 1 + 3 + 5 = 9; updating nums[1] to 2 gives [1, 2, 5];
 *              query [0..2] -> 1 + 2 + 5 = 8.
 *
 * Input:  nums = [-2, 0, 3, -5, 2, -1], operations = [[1, 0, 2], [1, 2, 5], [0, 3, 5], [1, 2, 5]]
 * Output: [1, -1, 9]
 * Explanation: Query [0..2] -> -2 + 0 + 3 = 1; query [2..5] -> 3 + (-5) + 2 + (-1) = -1;
 *              updating nums[3] to 5 makes nums[2..5] = [3, 5, 2, -1], so query [2..5] -> 9.
 * </pre>
 *
 * <p>Technique practised: Segment Tree — Implementation (Sum): Build tree, Process range query,
 * and Updating a Value (see {@code SegmentTree.md}, section "Implementation (Sum)").
 */
public class RangeSumQueryMutable {

    public static int[] processQueries(int[] nums, int[][] operations) {
        // TODO: Build a sum segment tree over nums and process update (type 0) and sum query (type 1) operations.
        return new int[0];
    }

    public static void main(String[] args) {
        runTest(
                "Basic sum and update",
                new int[]{1, 3, 5},
                new int[][]{{1, 0, 2}, {0, 1, 2}, {1, 0, 2}},
                new int[]{9, 8}
        );
        runTest(
                "Negative values and multiple updates",
                new int[]{-2, 0, 3, -5, 2, -1},
                new int[][]{{1, 0, 2}, {1, 2, 5}, {0, 3, 5}, {1, 2, 5}, {0, 0, 4}, {1, 0, 5}},
                new int[]{1, -1, 9, 13}
        );
        runTest(
                "Single element array",
                new int[]{10},
                new int[][]{{1, 0, 0}, {0, 0, -4}, {1, 0, 0}},
                new int[]{10, -4}
        );
        runTest(
                "Updates only with no queries",
                new int[]{1, 2, 3},
                new int[][]{{0, 1, 10}, {0, 2, 20}},
                new int[0]
        );
        runTest(
                "Empty input",
                new int[0],
                new int[0][0],
                new int[0]
        );
    }

    private static void runTest(String name, int[] nums, int[][] operations, int[] expected) {
        int[] actual = processQueries(nums, operations);
        boolean passed = Arrays.equals(expected, actual);
        System.out.printf("%s [%s]: expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL",
                name,
                Arrays.toString(expected),
                Arrays.toString(actual));
    }
}
