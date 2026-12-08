package com.example.coding.problemsolving.divideandconquer.exercises.optional;

import java.util.Arrays;

/**
 * Square Matrix Multiplication (Divide and Conquer / Strassen's Algorithm).
 *
 * Given two n x n integer matrices a and b, compute and
 * return their matrix product c = a * b. Implement using recursive submatrix
 * decomposition (standard 8-product D&C or Strassen's 7-product algorithm, padding
 * to the next power of two when n is not a power of two).
 *
 * Constraints:
 * - a and b are both n x n matrices (0 <= n <= 256)
 *
 * Examples:
 * - Input: a = [[1, 2], [3, 4]], b = [[5, 6], [7, 8]]
 * Output: [[19, 22], [43, 50]]
 * Explanation: Row-by-column dot products give c[0][0] = 1*5 + 2*7 = 19,
 * c[0][1] = 1*6 + 2*8 = 22, c[1][0] = 3*5 + 4*7 = 43, and
 * c[1][1] = 3*6 + 4*8 = 50.
 * - Input: a = [[3]], b = [[-4]]
 * Output: [[-12]]
 * Explanation: Base case of 1 x 1 matrices multiplies the single entries directly:
 * c[0][0] = 3 * (-4) = -12.
 *
 * Technique practised: Strassen's Matrix Multiplication — recursively split matrices
 * into quadrant submatrices, compute submatrix products, and combine quadrants
 * (see DivideAndConquer.md, section "Classic Problems -> 4. Strassen's Matrix Multiplication").
 */
public class P03_MatrixMultiplication {

    /**
     * Multiplies two n x n square matrices a and b.
     *
     * @param a first n x n matrix
     * @param b second n x n matrix
     * @return product matrix a * b
     */
    public static int[][] multiply(int[][] a, int[][] b) {
        // TODO: implement recursive divide-and-conquer / Strassen's matrix multiplication
        return new int[0][0];
    }

    private static void check(String name, int[][] a, int[][] b, int[][] expected) {
        int[][] actual = multiply(a, b);
        String status = Arrays.deepEquals(actual, expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | expected=%s | actual=%s%n",
                status, name, Arrays.deepToString(expected), Arrays.deepToString(actual));
    }

    public static void main(String[] args) {
        check("2x2 matrices",
                new int[][]{{1, 2}, {3, 4}},
                new int[][]{{5, 6}, {7, 8}},
                new int[][]{{19, 22}, {43, 50}});
        check("1x1 matrices",
                new int[][]{{3}},
                new int[][]{{-4}},
                new int[][]{{-12}});
        check("3x3 non-power-of-two",
                new int[][]{{1, 0, 2}, {-1, 3, 1}, {2, 1, 0}},
                new int[][]{{3, 1, 0}, {2, 1, 1}, {1, 0, 2}},
                new int[][]{{5, 1, 4}, {4, 2, 5}, {8, 3, 1}});
        check("4x4 with identity",
                new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}},
                new int[][]{{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}},
                new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}});
        check("0x0 empty",
                new int[0][0],
                new int[0][0],
                new int[0][0]);
    }
}
