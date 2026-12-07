package com.example.coding.problemsolving.dynamicprogramming.categories.knapsack.exercises.optional;

import java.util.Arrays;

/**
 * Last Stone Weight II
 *
 * <p>You are given an array of integers {@code stones} where {@code stones[i]} is the weight of
 * the {@code i}-th stone. On each turn, you choose any two stones and smash them together: if
 * they have weights {@code x <= y}, both are destroyed if {@code x == y}, or they leave a stone
 * of weight {@code y - x}. Return the smallest possible weight of the left stone (or {@code 0}
 * if no stones remain).
 *
 * <p>Hint: Smashing stones corresponds to partitioning them into two subsets with sums as close
 * to {@code totalSum / 2} as possible, returning {@code totalSum - 2 * bestSubsetSum}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= stones.length <= 30}</li>
 *   <li>{@code 1 <= stones[i] <= 100}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: stones = [2, 7, 4, 1, 8, 1]
 * Output: 1
 * Explanation: Total sum is 23; partitioning into [7, 4] (sum 11) and [2, 1, 8, 1] (sum 12) gives minimum difference 12 - 11 = 1.
 *
 * Input: stones = [31, 26, 33, 21, 40]
 * Output: 5
 * Explanation: Total sum is 151; the closest subset sum <= 75 is 73 ([33, 40]), leaving [31, 26, 21] (sum 78) and difference 78 - 73 = 5.
 * </pre>
 *
 * <p>Technique: Partition Equal Subset Sum / Minimum Subset Sum Difference (see
 * {@code Knapsack.md} section "Partition Equal Subset Sum").
 */
public class LastStoneWeightII {

    public static int lastStoneWeightII(int[] stones) {
        // TODO: implement using 0/1 subset sum DP up to totalSum / 2
        return 0;
    }

    public static void main(String[] args) {
        runTest("LeetCode example 1", new int[]{2, 7, 4, 1, 8, 1}, 1);
        runTest("LeetCode example 2", new int[]{31, 26, 33, 21, 40}, 5);
        runTest("Two unequal stones", new int[]{1, 2}, 1);
        runTest("Equal pair cancels", new int[]{5, 5}, 0);
        runTest("Single stone", new int[]{10}, 10);
        runTest("Empty array", new int[]{}, 0);
    }

    private static void runTest(String name, int[] stones, int expected) {
        int actual = lastStoneWeightII(stones);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf(
                "%s | %s | stones=%s | expected=%d, actual=%d%n",
                status, name, Arrays.toString(stones), expected, actual);
    }
}
