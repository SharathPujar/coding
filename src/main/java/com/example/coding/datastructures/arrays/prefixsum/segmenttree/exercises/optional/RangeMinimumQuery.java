package com.example.coding.datastructures.arrays.prefixsum.segmenttree.exercises.optional;

import java.util.Arrays;

/**
 * Range Minimum Query with Point Updates
 *
 * <p>Given an integer array {@code nums} and a sequence of {@code operations}, process each
 * operation in order:
 * <ul>
 *   <li>{@code {0, index, val}}: update {@code nums[index]} to {@code val}.</li>
 *   <li>{@code {1, left, right}}: find the minimum value in {@code nums[left..right]} inclusive.</li>
 * </ul>
 * Return an array containing the results of all type-{@code 1} query operations in order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= nums.length <= 10^5}</li>
 *   <li>{@code Integer.MIN_VALUE <= nums[i], val <= Integer.MAX_VALUE}</li>
 *   <li>{@code 0 <= index < nums.length}</li>
 *   <li>{@code 0 <= left <= right < nums.length}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  nums = [2, 5, 1, 4, 9, 3],
 *         operations = [[1, 0, 5], [1, 0, 1], [0, 2, 8], [1, 0, 5]]
 * Output: [1, 2, 2]
 * Explanation: Query [0..5] -> min(2,5,1,4,9,3) = 1; query [0..1] -> min(2,5) = 2; update nums[2] = 8
 *              gives [2, 5, 8, 4, 9, 3]; query [0..5] -> min(2,5,8,4,9,3) = 2.
 *
 * Input:  nums = [42], operations = [[1, 0, 0], [0, 0, 7], [1, 0, 0]]
 * Output: [42, 7]
 * Explanation: Query [0..0] returns 42; updating nums[0] to 7 changes nums to [7];
 *              query [0..0] then returns 7.
 * </pre>
 *
 * <p>Technique practised: Segment Tree — Concept (minimum queries in O(log n)) and
 * Implementation (Build tree, Process range query with identity {@code Integer.MAX_VALUE},
 * and Updating a Value by recomputing {@code min} along ancestors; see {@code SegmentTree.md},
 * sections "Concept" and "Implementation (Sum)").
 */
public class RangeMinimumQuery {

    public static int[] processMinQueries(int[] nums, int[][] operations) {
        // TODO: Build a min segment tree over nums and process update (type 0) and min query (type 1) operations.
        return new int[0];
    }

    public static void main(String[] args) {
        runTest(
                "Mixed range min queries and updates",
                new int[]{2, 5, 1, 4, 9, 3},
                new int[][]{{1, 0, 5}, {1, 0, 1}, {0, 2, 8}, {1, 0, 5}, {0, 4, -3}, {1, 3, 5}},
                new int[]{1, 2, 2, -3}
        );
        runTest(
                "Duplicate and negative values",
                new int[]{-5, -5, -5},
                new int[][]{{1, 0, 2}, {0, 1, -10}, {1, 1, 2}, {0, 1, 0}, {1, 0, 2}},
                new int[]{-5, -10, -5}
        );
        runTest(
                "Single element array",
                new int[]{42},
                new int[][]{{1, 0, 0}, {0, 0, 7}, {1, 0, 0}},
                new int[]{42, 7}
        );
        runTest(
                "Boundary integer values",
                new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE},
                new int[][]{{1, 0, 0}, {1, 0, 1}, {1, 0, 2}},
                new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE}
        );
        runTest(
                "Empty input",
                new int[0],
                new int[0][0],
                new int[0]
        );
    }

    private static void runTest(String name, int[] nums, int[][] operations, int[] expected) {
        int[] actual = processMinQueries(nums, operations);
        boolean passed = Arrays.equals(expected, actual);
        System.out.printf("%s [%s]: expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL",
                name,
                Arrays.toString(expected),
                Arrays.toString(actual));
    }
}
