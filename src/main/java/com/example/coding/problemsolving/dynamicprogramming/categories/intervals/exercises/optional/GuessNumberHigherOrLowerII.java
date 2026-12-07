package com.example.coding.problemsolving.dynamicprogramming.categories.intervals.exercises.optional;

/**
 * Guess Number Higher or Lower II
 *
 * <p>We are playing the Guessing Game. I pick a number from {@code 1} to {@code n}. You have to
 * guess which number I picked. Every time you guess wrong, I will tell you whether the number I
 * picked is higher or lower than your guess. Whenever you guess a particular number {@code x} and
 * you guess wrong, you pay {@code $x}. You win the game when you guess the number I picked.
 *
 * <p>Given a particular {@code n}, return the minimum amount of money you need to guarantee a win
 * regardless of what number I pick.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 200</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 10
 * Output: 16
 * Explanation: Start by guessing 7 ($7). If lower ([1..6]), guess 3 ($3) then 5 ($5) at worst;
 *   if higher ([8..10]), guess 9 ($9), which identifies 8 or 10. Worst-case cost is
 *   7 + max(3 + 5, 9) = 7 + 9 = $16.
 *
 * Input: n = 1
 * Output: 0
 * Explanation: Only 1 is possible, so guessing 1 wins immediately with $0 paid.
 * </pre>
 *
 * <p>Technique: Non-Merging Intervals — Pivot Minimax (trying every guess {@code k} in
 * {@code [i, j]} and taking the worst-case subinterval cost, see {@code Intervals.md} ->
 * "Non-Merging Intervals / Guess Number Higher or Lower II").
 */
public class GuessNumberHigherOrLowerII {

    public static int getMoneyAmount(int n) {
        // TODO: Implement using Non-Merging Interval DP with pivot k.
        return 0;
    }

    private static void check(String name, int n, int expected) {
        int actual = getMoneyAmount(n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | n=" + n
                + " | expected=" + expected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("n = 1 edge case", 1, 0);
        check("n = 2", 2, 1);
        check("n = 3", 3, 2);
        check("n = 4", 4, 4);
        check("n = 10 example", 10, 16);
    }
}
