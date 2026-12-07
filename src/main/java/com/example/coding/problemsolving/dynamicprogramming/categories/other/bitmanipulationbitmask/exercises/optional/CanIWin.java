package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises.optional;

/**
 * Can I Win
 *
 * <p>In the "100 game", two players take turns adding, to a running total, any integer from
 * {@code 1} to {@code maxChoosableInteger} without replacement. The player who first causes the
 * running total to reach or exceed {@code desiredTotal} wins. Given {@code maxChoosableInteger}
 * and {@code desiredTotal}, return {@code true} if the first player to move can force a win,
 * assuming both players play optimally.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= maxChoosableInteger <= 20}</li>
 *   <li>{@code 0 <= desiredTotal <= 300}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: maxChoosableInteger = 10, desiredTotal = 11
 * Output: false
 * Explanation: Whatever number x in 1..10 the first player picks, 11 - x is also in 1..10
 *              and unequal to x (since 2x != 11), so the second player can immediately pick
 *              11 - x to reach 11 and win.
 *
 * Input: maxChoosableInteger = 10, desiredTotal = 0
 * Output: true
 * Explanation: The running total starts at 0, which already reaches desiredTotal = 0,
 *              so the first player wins immediately before making a move.
 *
 * Input: maxChoosableInteger = 10, desiredTotal = 1
 * Output: true
 * Explanation: The first player can pick 1 (or any number in 1..10) on the first turn
 *              to reach or exceed desiredTotal = 1 and win immediately.
 * </pre>
 *
 * <p>Technique practised: Game-State Memoization with Bitmask DP ({@code memo[usedMask]})
 * (see {@code BitManipulationBitmask.md} - "Key Concepts: Bit Mask DP" and "Problems List").
 */
public class CanIWin {

    public static boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        // TODO: Implement top-down Bitmask DP memoizing whether current player wins from usedMask.
        return false;
    }

    private static void runTest(String name, int maxChoosable, int desiredTotal, boolean expected) {
        boolean actual = canIWin(maxChoosable, desiredTotal);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | max=%d, total=%d | expected=%b | actual=%b%n",
                status, name, maxChoosable, desiredTotal, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Max 10 target 11", 10, 11, false);
        runTest("Target 0 immediate win", 10, 0, true);
        runTest("Target 1 immediate win", 10, 1, true);
        runTest("Max 4 target 6", 4, 6, true);
        runTest("Unreachable total", 5, 50, false);
    }
}
