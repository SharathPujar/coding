package com.example.coding.problemsolving.dynamicprogramming.categories.other.math.exercises;

/**
 * Super Egg Drop
 *
 * <p>You are given {@code k} identical eggs and a building with {@code n} floors labeled
 * from {@code 1} to {@code n}. There exists a threshold floor {@code f} ({@code 0 <= f <= n})
 * such that any egg dropped from a floor higher than {@code f} will break, and any egg
 * dropped from floor {@code f} or below will not break (and can be reused).
 * Return the minimum number of moves required to determine {@code f} with certainty
 * in the worst case.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= k &lt;= 100</li>
 *   <li>1 &lt;= n &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>k = 1, n = 2 -&gt; 2</li>
 *   <li>k = 2, n = 6 -&gt; 3</li>
 *   <li>k = 3, n = 14 -&gt; 4</li>
 * </ul>
 *
 * <p>Technique: Mathematical Dynamic Programming (moves-by-eggs recurrence
 * {@code dp[m][k] = dp[m-1][k-1] + dp[m-1][k] + 1}) or DP with binary search
 * (see Math.md, section "### Hard" - Super Egg Drop).
 */
public class SuperEggDrop {

    /**
     * Computes the minimum number of egg drops needed in the worst case to find the critical floor.
     *
     * @param k number of available eggs
     * @param n number of floors
     * @return minimum guaranteed moves
     */
    public static int superEggDrop(int k, int n) {
        // TODO: implement using moves-based DP or binary-search minimax DP
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("single floor (k=4, n=1)", 1, superEggDrop(4, 1));
        check("one egg two floors (k=1, n=2)", 2, superEggDrop(1, 2));
        check("two eggs six floors (k=2, n=6)", 3, superEggDrop(2, 6));
        check("three eggs fourteen floors (k=3, n=14)", 4, superEggDrop(3, 14));
        check("classic 100 floors (k=2, n=100)", 14, superEggDrop(2, 100));
    }
}
