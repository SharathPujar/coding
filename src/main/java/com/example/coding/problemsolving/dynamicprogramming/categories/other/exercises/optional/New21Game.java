package com.example.coding.problemsolving.dynamicprogramming.categories.other.exercises.optional;

/**
 * New 21 Game
 *
 * <p>Alice plays a game starting with {@code 0} points and draws numbers while she has fewer than
 * {@code k} points. On each draw, she gains an integer uniformly at random from {@code [1, maxPts]}.
 * She stops drawing once she reaches {@code k} or more points. Return the probability that she ends
 * with {@code n} or fewer points.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= k &lt;= n &lt;= 10^4</li>
 *   <li>1 &lt;= maxPts &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: n = 10, k = 1, maxPts = 10<br>
 *     Output: 1.00000<br>
 *     Explanation: Starting at 0 (&lt; k = 1), Alice draws once from [1, 10], stops immediately
 *     with score &gt;= 1, and every outcome (1..10) is &lt;= n = 10, giving probability 10/10 = 1.00000.
 *   </li>
 *   <li>
 *     Input: n = 6, k = 1, maxPts = 10<br>
 *     Output: 0.60000<br>
 *     Explanation: Starting at 0 (&lt; k = 1), Alice draws once uniformly from [1, 10] and stops;
 *     6 of the 10 equally likely outcomes (1..6) are &lt;= n = 6, giving probability 6/10 = 0.60000.
 *   </li>
 *   <li>
 *     Input: n = 21, k = 17, maxPts = 10<br>
 *     Output: 0.73278<br>
 *     Explanation: Terminal states have dp[17..21] = 1 and dp[22..26] = 0. Applying
 *     dp[x] = sum(dp[x+1..x+10]) / 10 backward yields dp[16] = 0.5, dp[15] = 0.55, and dp[0] ≈ 0.73278.
 *   </li>
 * </ul>
 *
 * <p>Technique: DP on Probabilities (Other.md: "DP on Probabilities" - sliding-window probability
 * transition).
 */
public class New21Game {

    private static final double EPSILON = 1e-5;

    /**
     * Computes the probability of ending with at most {@code n} points.
     *
     * @param n      maximum winning point total
     * @param k      threshold at which Alice stops drawing
     * @param maxPts maximum value of a single draw
     * @return probability in [0.0, 1.0]
     */
    public static double new21Game(int n, int k, int maxPts) {
        // TODO: Implement probability DP with a sliding window sum of the last maxPts active states.
        return 0.0;
    }

    private static void check(String name, int n, int k, int maxPts, double expected) {
        double actual = new21Game(n, k, maxPts);
        String status = (Math.abs(expected - actual) <= EPSILON) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | n=%d, k=%d, maxPts=%d | expected=%.5f | actual=%.5f%n",
                status, name, n, k, maxPts, expected, actual);
    }

    public static void main(String[] args) {
        check("single draw always wins", 10, 1, 10, 1.0);
        check("single draw partial", 6, 1, 10, 0.6);
        check("classic 21 game", 21, 17, 10, 0.73278);
        check("k equals zero", 0, 0, 1, 1.0);
        check("small exact 1.0", 3, 2, 2, 1.0);
        check("small exact 0.75", 2, 2, 2, 0.75);
    }
}
