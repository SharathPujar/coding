package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

import java.util.Arrays;

/**
 * Russian Doll Envelopes
 *
 * <p>You are given a 2D array of integers {@code envelopes} where {@code envelopes[i] = [wi, hi]}
 * represents the width and the height of an envelope. One envelope can fit into another if and only
 * if both the width and height of one envelope are strictly greater than the width and height of
 * the other envelope. Return the maximum number of envelopes you can Russian doll (put one inside
 * the other). Rotation is not allowed.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= envelopes.length &lt;= 10^5</li>
 *   <li>envelopes[i].length == 2</li>
 *   <li>1 &lt;= wi, hi &lt;= 10^5</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: envelopes = [[5, 4], [6, 4], [6, 7], [2, 3]]<br>
 *       Output: 3<br>
 *       Explanation: Sorting by width asc and height desc gives [2, 3], [5, 4], [6, 7], [6, 4]; the LIS on heights [3, 4, 7, 4] has length 3 ([2, 3] -&gt; [5, 4] -&gt; [6, 7]).</li>
 *   <li>Input: envelopes = [[1, 1], [1, 1], [1, 1]]<br>
 *       Output: 1<br>
 *       Explanation: All envelopes have the same size [1, 1], and nesting requires strictly greater width and height, so only 1 envelope can be chosen.</li>
 * </ul>
 *
 * <p>Technique: Sort + Longest Increasing Subsequence
 * (Classic.md - "Longest Increasing Subsequence").
 */
public class RussianDollEnvelopes {

    public static int maxEnvelopes(int[][] envelopes) {
        // TODO: Sort by width asc (and height desc on ties), then find LIS on heights
        return 0;
    }

    public static void main(String[] args) {
        runTest("Standard nesting", new int[][]{{5, 4}, {6, 4}, {6, 7}, {2, 3}}, 3);
        runTest("All identical envelopes", new int[][]{{1, 1}, {1, 1}, {1, 1}}, 1);
        runTest("Tie on width resolved by height", new int[][]{{4, 5}, {4, 6}, {6, 7}, {2, 3}, {1, 1}}, 4);
        runTest("Single envelope", new int[][]{{3, 4}}, 1);
        runTest("Widths up while heights down", new int[][]{{1, 10}, {2, 9}, {3, 8}}, 1);
    }

    private static void runTest(String name, int[][] envelopes, int expected) {
        int actual = maxEnvelopes(envelopes);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | input=%s | expected=%d | actual=%d%n",
                status, name, Arrays.deepToString(envelopes), expected, actual);
    }
}
