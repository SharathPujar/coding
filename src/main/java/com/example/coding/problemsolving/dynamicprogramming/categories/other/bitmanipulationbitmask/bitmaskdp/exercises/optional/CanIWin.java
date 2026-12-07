package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.bitmaskdp.exercises.optional;

/**
 * Can I Win
 *
 * <p>In the "100 game" two players take turns adding, to a running total, any integer from 1 to 10.
 * The player who first causes the running total to reach or exceed 100 wins.
 *
 * <p>Given {@code maxChoosableInteger} and {@code desiredTotal}, return {@code true} if the first
 * player to move can force a win assuming both players play optimally, or {@code false} otherwise.
 * Players cannot reuse integers once chosen.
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
 * Explanation: Regardless of which number x in 1..10 the first player picks, x < 11
 *   and 11 - x is a different unused number in 1..10 (since 2x != 11). The second
 *   player can always pick 11 - x on the next turn to reach 11 and win.
 *
 * Input: maxChoosableInteger = 10, desiredTotal = 0
 * Output: true
 * Explanation: The running total starts at 0, which already meets desiredTotal = 0
 *   (and any first pick >= 1 exceeds it), so the first player wins immediately.
 *
 * Input: maxChoosableInteger = 10, desiredTotal = 12
 * Output: true
 * Explanation: Player 1 picks 1 (total = 1). Whatever y in 2..10 Player 2 picks next
 *   gives total 1 + y <= 11; Player 1 can then win immediately by picking 11 - y
 *   (still unused in 2..9 since 2y != 11), or any remaining number >= 2 if y = 10.
 * </pre>
 *
 * <p>Technique: Bitmask DP basics and bit operations (BitmaskDP.md — Sections 1 &amp; 2: What bitmask
 * DP is, Bit operations in Java; state {@code dp[mask]} over the subset of chosen numbers).
 */
public class CanIWin {

    /**
     * Determines whether the first player can force a win.
     *
     * @param maxChoosableInteger maximum integer (1..maxChoosableInteger) that can be picked
     * @param desiredTotal running total needed to win
     * @return true if the first player can force a win, false otherwise
     */
    public static boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        // TODO: implement using bitmask DP (memoize over chosen-numbers mask)
        return false;
    }

    public static void main(String[] args) {
        check("desiredTotal is 0", true, canIWin(10, 0));
        check("single turn win", true, canIWin(10, 1));
        check("exact max choosable", true, canIWin(4, 4));
        check("unreachable total", false, canIWin(10, 56));
        check("classic lose (10, 11)", false, canIWin(10, 11));
        check("classic win (10, 12)", true, canIWin(10, 12));
        check("small win (4, 6)", true, canIWin(4, 6));
        check("small lose (3, 4)", false, canIWin(3, 4));
    }

    private static void check(String name, boolean expected, boolean actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + " actual=" + actual);
    }
}
