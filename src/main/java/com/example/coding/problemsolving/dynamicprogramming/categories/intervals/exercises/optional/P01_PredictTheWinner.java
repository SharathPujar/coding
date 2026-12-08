package com.example.coding.problemsolving.dynamicprogramming.categories.intervals.exercises.optional;

import java.util.Arrays;

/**
 * Predict the Winner
 *
 * You are given an integer array nums. Two players are playing a game with this array:
 * player 1 and player 2. Player 1 and player 2 take turns, with player 1 starting first. Both
 * players start the game with a score of 0. At each turn, the player takes one of the numbers from
 * either end of the array (i.e., nums[0] or nums[nums.length - 1]), which reduces
 * the size of the array by 1. The player adds the chosen number to their score. The game ends
 * when there are no more numbers in the array.
 *
 * Return true if Player 1 can win the game. If the scores of both players are equal,
 * then player 1 is still the winner, and you should also return true. Both players play
 * optimally.
 *
 * Constraints:
 * - 1 <= nums.length <= 20
 * - 0 <= nums[i] <= 10^7
 *
 * Examples:
 * Input: nums = [1, 5, 2]
 * Output: false
 * Explanation: Whether Player 1 picks 1 (leaving [5, 2]) or 2 (leaving [1, 5]),
 * Player 2 takes 5 and leaves the remaining number, scoring 5 against Player 1's max of 3.
 *
 * Input: nums = [1, 5, 233, 7]
 * Output: true
 * Explanation: Player 1 picks 1 (leaving [5, 233, 7]); whichever end (5 or 7) Player 2 takes,
 * Player 1 takes 233 next, finishing with 1 + 233 = 234 vs. Player 2's 5 + 7 = 12.
 *
 * Technique: Non-Merging Intervals — Shrink the Ends (Interval DP minimax over [i, j],
 * see Intervals.md -> "Non-Merging Intervals / Template (shrink the ends)").
 */
public class P01_PredictTheWinner {

    public static boolean predictTheWinner(int[] nums) {
        // TODO: Implement using Non-Merging Interval DP (shrink the ends).
        return false;
    }

    private static void check(String name, int[] nums, boolean expected) {
        boolean actual = predictTheWinner(nums);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | input=" + Arrays.toString(nums)
                + " | expected=" + expected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("three elements lose", new int[]{1, 5, 2}, false);
        check("four elements win", new int[]{1, 5, 233, 7}, true);
        check("stone game example", new int[]{5, 3, 4, 5}, true);
        check("single element", new int[]{1}, true);
        check("equal pair tie goes to p1", new int[]{1, 1}, true);
        check("single zero", new int[]{0}, true);
        check("large middle trap", new int[]{1, 100, 1}, false);
    }
}
