package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

import java.util.Arrays;

/**
 * Boolean Matrix Multiplication (Four Russians Method)
 *
 * Given two n x n boolean matrices a and b, compute their boolean
 * product c where c[i][j] = OR_{k=0}^{n-1} (a[i][k] && b[k][j]).
 *
 * Using the Four Russians Method, partition the n columns of a and rows of
 * b into blocks of size m = max(1, floor(log2(n))). Precompute the row-OR
 * combinations for all 2^m subsets of rows in each block of b, and answer each
 * row of a by looking up and OR-ing the precomputed block results.
 *
 * Constraints:
 * - 0 <= n <= 512
 * - a and b are n x n square matrices.
 *
 * Examples:
 * -
 * Input: a = [[true, false], [false, true]], b = [[false, true], [true, false]]
 * Output: [[false, true], [true, false]]
 * Explanation: a is the 2x2 identity matrix, so row 0 selects row 0 of b
 * ([false, true]) and row 1 selects row 1 of b ([true, false]).
 *
 * -
 * Input: a = [[true, true], [false, false]], b = [[true, false], [false, true]]
 * Output: [[true, true], [false, false]]
 * Explanation: Row 0 of a ([true, true]) ORs rows 0 and 1 of b
 * ([true, false] | [false, true] = [true, true]), while row 1 ([false, false])
 * selects no rows of b, producing [false, false].
 *
 * Technique practised: Four Russians Method (Optimizations.md, Section 11).
 */
public class P11_BooleanMatrixMultiplication {

    /**
     * Computes the boolean matrix product of square matrices a and b.
     *
     * @param a first n x n boolean matrix
     * @param b second n x n boolean matrix
     * @return n x n boolean product matrix
     */
    public static boolean[][] multiplyBooleanMatrices(boolean[][] a, boolean[][] b) {
        // TODO: Implement using the Four Russians block precomputation method.
        return new boolean[0][0];
    }

    private static void check(String name, boolean[][] a, boolean[][] b, boolean[][] expected) {
        boolean[][] actual = multiplyBooleanMatrices(a, b);
        String status = Arrays.deepEquals(actual, expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name
                + " | expected=" + Arrays.deepToString(expected)
                + ", actual=" + Arrays.deepToString(actual));
    }

    public static void main(String[] args) {
        check("empty matrices", new boolean[][] {}, new boolean[][] {}, new boolean[][] {});
        check("1x1 true-false",
                new boolean[][] {{true}},
                new boolean[][] {{false}},
                new boolean[][] {{false}});
        check("1x1 true-true",
                new boolean[][] {{true}},
                new boolean[][] {{true}},
                new boolean[][] {{true}});
        check("2x2 identity left",
                new boolean[][] {{true, false}, {false, true}},
                new boolean[][] {{false, true}, {true, false}},
                new boolean[][] {{false, true}, {true, false}});
        check("3x3 row OR combination",
                new boolean[][] {
                    {true, false, false},
                    {false, true, true},
                    {false, false, false}
                },
                new boolean[][] {
                    {false, true, false},
                    {false, false, true},
                    {true, false, false}
                },
                new boolean[][] {
                    {false, true, false},
                    {true, false, true},
                    {false, false, false}
                });
    }
}
