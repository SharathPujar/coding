package com.example.coding.graphs.flowsandcuts.exercises.optional;

/**
 * Problem: Project Selection Maximum Profit
 *
 * <p>You are given {@code n} candidate projects labeled {@code 0} to {@code n - 1}. Each project
 * {@code i} has an integer profit {@code profits[i]}, which may be positive (net revenue) or
 * negative (net cost). You are also given prerequisite pairs {@code dependencies[k] = [a, b]},
 * meaning that if you select project {@code a}, you must also select project {@code b}.
 *
 * <p>Choose a valid subset of projects (possibly empty, which yields profit {@code 0}) to
 * maximize the sum of profits of the selected projects.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= n <= 200}</li>
 *   <li>{@code -10^4 <= profits[i] <= 10^4}</li>
 *   <li>{@code 0 <= a, b < n}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Example 1:
 *   profits = [10, -4, -3]
 *   dependencies = [[0, 1], [0, 2]]
 *   Output: 3
 *   Explanation: Selecting project 0 (+10) requires selecting both prerequisites 1 (-4) and
 *     2 (-3); picking {0, 1, 2} yields 10 - 4 - 3 = 3, beating the empty set (0).
 *
 * Example 2:
 *   profits = [5, -8, 2]
 *   dependencies = [[0, 1], [2, 1]]
 *   Output: 0
 *   Explanation: Both project 0 (+5) and project 2 (+2) require project 1 (-8), so any non-empty
 *     valid subset loses money ({0, 1}: -3; {2, 1}: -6; {0, 1, 2}: 5 - 8 + 2 = -1). Choosing {} gives 0.
 * </pre>
 *
 * <p>Technique: Minimum Cut reduction (s-t cut closure problem: connect source to profitable
 * projects, costly projects to sink, and dependencies with infinite capacity)
 * (FlowsAndCuts.md: "Minimum Cut", "Ford-Fulkerson Algorithm").
 */
public class ProjectSelectionMaxProfit {

    /**
     * Returns the maximum net profit achievable from a valid dependency-closed subset of projects.
     *
     * @param profits      profit (or negative cost) of each project
     * @param dependencies pairs [a, b] meaning selecting project a requires selecting project b
     * @return maximum achievable total profit
     */
    public static int maxProjectProfit(int[] profits, int[][] dependencies) {
        // TODO: Reduce to Minimum s-t Cut (totalPositiveProfit - maxFlow).
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("Single profitable project with two costs", 3, maxProjectProfit(
                new int[]{10, -4, -3},
                new int[][]{{0, 1}, {0, 2}}
        ));

        check("Shared dependency amortized across two projects", 3, maxProjectProfit(
                new int[]{5, -6, 4},
                new int[][]{{0, 1}, {2, 1}}
        ));

        check("Shared dependency too expensive, select empty", 0, maxProjectProfit(
                new int[]{5, -8, 2},
                new int[][]{{0, 1}, {2, 1}}
        ));

        check("Independent projects", 10, maxProjectProfit(
                new int[]{3, -5, 7, -1},
                new int[][]{}
        ));

        check("Two disjoint components, pick only profitable one", 8, maxProjectProfit(
                new int[]{10, -2, 5, -20},
                new int[][]{{0, 1}, {2, 3}}
        ));

        check("Empty project list", 0, maxProjectProfit(
                new int[]{},
                new int[][]{}
        ));
    }
}
