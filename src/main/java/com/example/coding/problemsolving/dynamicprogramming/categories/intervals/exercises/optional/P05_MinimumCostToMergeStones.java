package com.example.coding.problemsolving.dynamicprogramming.categories.intervals.exercises.optional;

import java.util.Arrays;

/**
 * Minimum Cost to Merge Stones
 *
 * There are n piles of stones arranged in a row. The i-th pile has
 * stones[i] stones. A move consists of merging exactly k consecutive piles into
 * one pile, and the cost of this move is equal to the total number of stones in these k
 * piles.
 *
 * Return the minimum cost to merge all piles of stones into one pile. If it is impossible,
 * return -1.
 *
 * Constraints:
 * - 1 <= stones.length <= 30
 * - 1 <= stones[i] <= 100
 * - 2 <= k <= 30
 *
 * Examples:
 * Input: stones = [3, 2, 4, 1], k = 2
 * Output: 20
 * Explanation: Merge [3, 2] (cost 5) -> [5, 4, 1], merge [4, 1] (cost 5) -> [5, 5],
 * then merge [5, 5] (cost 10) -> [10], totaling 5 + 5 + 10 = 20.
 *
 * Input: stones = [3, 2, 4, 1], k = 3
 * Output: -1
 * Explanation: Each merge of k = 3 piles reduces the pile count by k - 1 = 2;
 * from 4 piles we reach 2 piles and cannot merge down to 1 ((4 - 1) % 2 != 0).
 *
 * Input: stones = [3, 5, 1, 2, 6], k = 3
 * Output: 25
 * Explanation: Merge [5, 1, 2] (cost 8) -> [3, 8, 6], then merge [3, 8, 6] (cost 17) -> [17],
 * totaling 8 + 17 = 25.
 *
 * Technique: Merging Intervals — Split Point m with step k - 1 and Prefix Sums
 * (see Intervals.md -> "Merging Intervals / Minimum Cost to Merge Stones" and
 * "Cases that need extra care").
 */
public class P05_MinimumCostToMergeStones {

    public static int mergeStones(int[] stones, int k) {
        // TODO: Implement using Merging Intervals DP with step (k - 1) and prefix sums.
        return 0;
    }

    private static void check(String name, int[] stones, int k, int expected) {
        int actual = mergeStones(stones, k);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | stones=" + Arrays.toString(stones)
                + ", k=" + k + " | expected=" + expected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("k = 2 four piles", new int[]{3, 2, 4, 1}, 2, 20);
        check("impossible merge", new int[]{3, 2, 4, 1}, 3, -1);
        check("k = 3 five piles", new int[]{3, 5, 1, 2, 6}, 3, 25);
        check("single pile edge case", new int[]{10}, 2, 0);
        check("exact k piles", new int[]{1, 2, 3}, 3, 6);
    }
}
