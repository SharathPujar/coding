package com.example.coding.problemsolving.dynamicprogramming.categories.other.exercises.optional;

/**
 * Soup Servings
 *
 * <p>There are two types of soup: type A and type B, initially {@code n} ml each. On each turn, one
 * of four serving operations is chosen uniformly at random (probability 0.25 each):
 * <ol>
 *   <li>Serve 100 ml of A and 0 ml of B</li>
 *   <li>Serve 75 ml of A and 25 ml of B</li>
 *   <li>Serve 50 ml of A and 50 ml of B</li>
 *   <li>Serve 25 ml of A and 75 ml of B</li>
 * </ol>
 * When the remaining volume of a soup drops to {@code 0} or less, that soup is empty. Return the
 * probability that soup A becomes empty first, plus half the probability that A and B become empty
 * at the same time.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= n &lt;= 10^9</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: n = 50<br>
 *     Output: 0.62500<br>
 *     Explanation: In 25 ml units, n = 50 is state (2, 2). The 4 equal-probability operations move
 *     to (-2, 2) [1.0], (-1, 1) [1.0], (0, 0) [0.5], and (1, -1) [0.0], averaging (1 + 1 + 0.5 + 0) / 4 = 0.62500.
 *   </li>
 *   <li>
 *     Input: n = 100<br>
 *     Output: 0.71875<br>
 *     Explanation: In 25 ml units, state (4, 4) transitions equally to (0, 4) [1.0], (1, 3) [0.875],
 *     (2, 2) [0.625], and (3, 1) [0.375], giving (1.0 + 0.875 + 0.625 + 0.375) / 4 = 0.71875.
 *   </li>
 * </ul>
 *
 * <p>Technique: DP on Probabilities (Other.md: "DP on Probabilities" - scaled 25 ml state DP with
 * large-n asymptotic cutoff).
 */
public class SoupServings {

    private static final double EPSILON = 1e-5;

    /**
     * Computes the probability that soup A empties first plus 0.5 times the tie probability.
     *
     * @param n initial volume in milliliters of each soup
     * @return resulting probability
     */
    public static double soupServings(int n) {
        // TODO: Implement memoized probability DP scaled by ceil(n / 25.0), returning 1.0 for large n.
        return 0.0;
    }

    private static void check(String name, int n, double expected) {
        double actual = soupServings(n);
        String status = (Math.abs(expected - actual) <= EPSILON) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | n=%d | expected=%.5f | actual=%.5f%n",
                status, name, n, expected, actual);
    }

    public static void main(String[] args) {
        check("zero initial soup", 0, 0.5);
        check("one unit (25 ml)", 25, 0.625);
        check("two units (50 ml)", 50, 0.625);
        check("four units (100 ml)", 100, 0.71875);
        check("large n convergence", 5000, 1.0);
    }
}
