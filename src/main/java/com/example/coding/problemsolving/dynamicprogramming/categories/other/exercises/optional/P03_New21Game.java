package com.example.coding.problemsolving.dynamicprogramming.categories.other.exercises.optional;

/**
 * New 21 Game
 *
 * Alice plays a game starting with 0 points and draws numbers while she has fewer than
 * k points. On each draw, she gains an integer uniformly at random from [1, maxPts].
 * She stops drawing once she reaches k or more points. Return the probability that she ends
 * with n or fewer points.
 *
 * Constraints:
 * - 0 <= k <= n <= 10^4
 * - 1 <= maxPts <= 10^4
 *
 * Examples:
 * -
 * Input: n = 10, k = 1, maxPts = 10
 * Output: 1.00000
 * Explanation: Starting at 0 (< k = 1), Alice draws once from [1, 10], stops immediately
 * with score >= 1, and every outcome (1..10) is <= n = 10, giving probability 10/10 = 1.00000.
 *
 * -
 * Input: n = 6, k = 1, maxPts = 10
 * Output: 0.60000
 * Explanation: Starting at 0 (< k = 1), Alice draws once uniformly from [1, 10] and stops;
 * 6 of the 10 equally likely outcomes (1..6) are <= n = 6, giving probability 6/10 = 0.60000.
 *
 * -
 * Input: n = 21, k = 17, maxPts = 10
 * Output: 0.73278
 * Explanation: Terminal states have dp[17..21] = 1 and dp[22..26] = 0. Applying
 * dp[x] = sum(dp[x+1..x+10]) / 10 backward yields dp[16] = 0.5, dp[15] = 0.55, and dp[0] ≈ 0.73278.
 *
 * Technique: DP on Probabilities (Other.md: "DP on Probabilities" - sliding-window probability
 * transition).
 */
public class P03_New21Game {

    private static final double EPSILON = 1e-5;

    /**
     * Computes the probability of ending with at most n points.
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
