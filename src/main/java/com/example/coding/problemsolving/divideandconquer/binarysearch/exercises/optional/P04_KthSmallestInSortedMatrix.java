package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises.optional;

/**
 * Kth Smallest Element in a Sorted Matrix.
 *
 * Given an n x n matrix where each of the rows and columns is sorted in
 * ascending order, return the k-th smallest element in the matrix. Note that it is the
 * k-th smallest element in the sorted order, not the k-th distinct element.
 *
 * Constraints:
 * - n == matrix.length == matrix[i].length
 * - 1 <= n <= 300
 * - -10^9 <= matrix[i][j] <= 10^9
 * - 1 <= k <= n^2
 *
 * Examples:
 * Input: matrix = [[1, 5, 9], [10, 11, 13], [12, 13, 15]], k = 8
 * Output: 13
 * Explanation: Sorted elements are [1, 5, 9, 10, 11, 12, 13, 13, 15]; counting duplicates, the 8th element is 13.
 *
 * Input: matrix = [[-5]], k = 1
 * Output: -5
 * Explanation: The 1x1 matrix contains a single element -5, so the 1st smallest element is -5.
 *
 * Technique: Binary Search on Value Range with Counting Predicate
 * (see BinarySearch.md — section "Binary Search",
 * "Kth Smallest Element in a Sorted Matrix").
 */
public class P04_KthSmallestInSortedMatrix {

    public static int kthSmallest(int[][] matrix, int k) {
        // TODO: implement binary search over [matrix[0][0], matrix[n-1][n-1]] counting <= mid
        return 0;
    }

    public static void main(String[] args) {
        check("3x3 matrix k=8", new int[][]{{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 8, 13);
        check("1x1 negative", new int[][]{{-5}}, 1, -5);
        check("duplicate values", new int[][]{{1, 2}, {1, 3}}, 2, 1);
        check("first element", new int[][]{{1, 2}, {3, 4}}, 1, 1);
        check("last element", new int[][]{{1, 2}, {3, 4}}, 4, 4);
        check("all negative with duplicates", new int[][]{{-5, -4}, {-5, -4}}, 3, -4);
    }

    private static void check(String name, int[][] matrix, int k, int expected) {
        int actual = kthSmallest(matrix, k);
        boolean pass = actual == expected;
        System.out.printf("[%s] %s | expected=%d, actual=%d%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }
}
