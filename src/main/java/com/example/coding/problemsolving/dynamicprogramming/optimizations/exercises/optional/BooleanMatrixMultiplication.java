package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

import java.util.Arrays;

/**
 * Boolean Matrix Multiplication (Four Russians Method)
 *
 * <p>Given two {@code n x n} boolean matrices {@code a} and {@code b}, compute their boolean
 * product {@code c} where {@code c[i][j] = OR_{k=0}^{n-1} (a[i][k] && b[k][j])}.
 *
 * <p>Using the Four Russians Method, partition the {@code n} columns of {@code a} and rows of
 * {@code b} into blocks of size {@code m = max(1, floor(log2(n)))}. Precompute the row-OR
 * combinations for all {@code 2^m} subsets of rows in each block of {@code b}, and answer each
 * row of {@code a} by looking up and OR-ing the precomputed block results.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 512}</li>
 *   <li>{@code a} and {@code b} are {@code n x n} square matrices.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code a = [[true, false], [false, true]], b = [[false, true], [true, false]]}<br>
 *     Output: {@code [[false, true], [true, false]]}<br>
 *     Explanation: {@code a} is the 2x2 identity matrix, so row 0 selects row 0 of {@code b}
 *     ({@code [false, true]}) and row 1 selects row 1 of {@code b} ({@code [true, false]}).
 *   </li>
 *   <li>
 *     Input: {@code a = [[true, true], [false, false]], b = [[true, false], [false, true]]}<br>
 *     Output: {@code [[true, true], [false, false]]}<br>
 *     Explanation: Row 0 of {@code a} ({@code [true, true]}) ORs rows 0 and 1 of {@code b}
 *     ({@code [true, false] | [false, true] = [true, true]}), while row 1 ({@code [false, false]})
 *     selects no rows of {@code b}, producing {@code [false, false]}.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Four Russians Method</b> (Optimizations.md, Section 11).
 */
public class BooleanMatrixMultiplication {

    /**
     * Computes the boolean matrix product of square matrices {@code a} and {@code b}.
     *
     * @param a first {@code n x n} boolean matrix
     * @param b second {@code n x n} boolean matrix
     * @return {@code n x n} boolean product matrix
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
