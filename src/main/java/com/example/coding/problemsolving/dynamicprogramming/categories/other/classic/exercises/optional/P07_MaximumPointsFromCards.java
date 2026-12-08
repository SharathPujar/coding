package com.example.coding.problemsolving.dynamicprogramming.categories.other.classic.exercises.optional;

import java.util.Arrays;

/**
 * Maximum Points You Can Obtain from Cards
 *
 * There are several cards arranged in a row, and each card has an associated number of points
 * given in the integer array cardPoints. In one step, you can take one card from the
 * beginning or from the end of the row. You have to take exactly k cards. Return the
 * maximum score you can obtain.
 *
 * Constraints:
 * - 1 <= cardPoints.length <= 10^5
 * - 1 <= cardPoints[i] <= 10^4
 * - 1 <= k <= cardPoints.length
 *
 * Examples:
 * - Input: cardPoints = [1, 2, 3, 4, 5, 6, 1], k = 3
 * Output: 12
 * Explanation: Checking all front/rear splits of size 3 gives 0+12=12 (0 front, [5, 6, 1] rear), 1+7=8, 3+1=4, and 6+0=6; the maximum is 12.
 * - Input: cardPoints = [2, 2, 2], k = 2
 * Output: 4
 * Explanation: Every card is worth 2 points, so any 2 cards chosen from the front or back sum to 2 + 2 = 4.
 *
 * Technique: Prefix & Suffix Cumulative Sum
 * (Classic.md - "Cumulative Sum").
 */
public class P07_MaximumPointsFromCards {

    public static int maxScore(int[] cardPoints, int k) {
        // TODO: Combine front and rear prefix sums for i in 0..k
        return 0;
    }

    public static void main(String[] args) {
        runTest("Take all from rear", new int[]{1, 2, 3, 4, 5, 6, 1}, 3, 12);
        runTest("Uniform values", new int[]{2, 2, 2}, 2, 4);
        runTest("Take all cards", new int[]{9, 7, 7, 9, 7, 7, 9}, 7, 55);
        runTest("k equals 1", new int[]{1, 1000, 1}, 1, 1);
        runTest("Split front and rear", new int[]{1, 79, 80, 1, 1, 1, 200, 1}, 3, 202);
    }

    private static void runTest(String name, int[] cardPoints, int k, int expected) {
        int actual = maxScore(cardPoints, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | cardPoints=%s, k=%d | expected=%d | actual=%d%n",
                status, name, Arrays.toString(cardPoints), k, expected, actual);
    }
}
