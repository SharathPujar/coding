package com.example.coding.problemsolving.dynamicprogramming.categories.intervals.exercises.optional;

import java.util.Arrays;

/**
 * Matrix Chain Multiplication
 *
 * Given a sequence of matrices represented by an array dimensions of length
 * m, where the i-th matrix (0-indexed, for 0 <= i < m - 1) has dimensions
 * dimensions[i] x dimensions[i + 1], find the minimum number of scalar multiplications
 * needed to multiply the entire chain of matrices together.
 *
 * Constraints:
 * - 2 <= dimensions.length <= 100
 * - 1 <= dimensions[i] <= 500
 *
 * Examples:
 * Input: dimensions = [40, 20, 30, 10, 30]
 * Output: 26000
 * Explanation: With matrices A(40x20), B(20x30), C(30x10), D(10x30), parenthesize as
 * (A(BC))D: B*C = 20*30*10 = 6000, A*(BC) = 40*20*10 = 8000, (A(BC))*D = 40*10*30 = 12000,
 * totaling 6000 + 8000 + 12000 = 26000.
 *
 * Input: dimensions = [10, 30, 5, 60]
 * Output: 4500
 * Explanation: With matrices A(10x30), B(30x5), C(5x60), parenthesize as (AB)C:
 * A*B = 10*30*5 = 1500, (AB)*C = 10*5*60 = 3000, totaling 1500 + 3000 = 4500.
 *
 * Technique: Merging Intervals — Split Point k (partitioning [i..j] into
 * [i..k] and [k+1..j], see Intervals.md ->
 * "Merging Intervals / Matrix Chain Multiplication").
 */
public class P03_MatrixChainMultiplication {

    public static int minMultiplications(int[] dimensions) {
        // TODO: Implement using Merging Intervals DP (split point k).
        return 0;
    }

    private static void check(String name, int[] dimensions, int expected) {
        int actual = minMultiplications(dimensions);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | dimensions=" + Arrays.toString(dimensions)
                + " | expected=" + expected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("four matrices", new int[]{40, 20, 30, 10, 30}, 26000);
        check("three matrices", new int[]{10, 30, 5, 60}, 4500);
        check("single matrix edge case", new int[]{10, 20}, 0);
        check("two matrices", new int[]{10, 20, 30}, 6000);
        check("small chain", new int[]{1, 2, 3, 4, 3}, 30);
    }
}
