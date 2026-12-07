package com.example.coding.problemsolving.dynamicprogramming.optimizations.exercises.optional;

/**
 * Traveling Salesman Problem (TSP)
 *
 * <p>Given an {@code n x n} matrix {@code dist} where {@code dist[i][j]} is the cost to travel from
 * city {@code i} to city {@code j}, find the minimum total cost of a tour that starts at city
 * {@code 0}, visits every other city exactly once, and returns to city {@code 0}. Return {@code 0}
 * when {@code n == 1}, and {@code -1} when {@code dist} is null or empty.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 16}</li>
 *   <li>{@code 0 <= dist[i][j] <= 10^6}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *     Input: {@code dist = [[0, 10, 15, 20], [10, 0, 35, 25], [15, 35, 0, 30], [20, 25, 30, 0]]}<br>
 *     Output: {@code 80}<br>
 *     Explanation: The minimum Hamiltonian cycle is {@code 0 -> 1 -> 3 -> 2 -> 0} with total cost
 *     {@code dist[0][1] + dist[1][3] + dist[3][2] + dist[2][0] = 10 + 25 + 30 + 15 = 80}.
 *   </li>
 *   <li>
 *     Input: {@code dist = [[0, 5], [7, 0]]}<br>
 *     Output: {@code 12}<br>
 *     Explanation: The only Hamiltonian cycle visiting both cities is {@code 0 -> 1 -> 0} with cost
 *     {@code dist[0][1] + dist[1][0] = 5 + 7 = 12}.
 *   </li>
 * </ul>
 *
 * <p>Technique practised: <b>Bitmasking</b> (Optimizations.md, Section 4).
 */
public class TravelingSalesmanProblem {

    /**
     * Returns the minimum cost of a Hamiltonian cycle starting and ending at city 0.
     *
     * @param dist {@code n x n} travel cost matrix
     * @return minimum tour cost, or -1 if invalid/empty
     */
    public static int minTourCost(int[][] dist) {
        // TODO: Implement using Bitmask DP over visited city subsets and last visited city.
        return 0;
    }

    private static void check(String name, int[][] dist, int expected) {
        int actual = minTourCost(dist);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("empty matrix", new int[][] {}, -1);
        check("single city", new int[][] {{0}}, 0);
        check("two cities asymmetric", new int[][] {{0, 5}, {7, 0}}, 12);
        check("four cities symmetric", new int[][] {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
        }, 80);
        check("four cities directed cycle", new int[][] {
            {0, 1, 10, 10},
            {10, 0, 1, 10},
            {10, 10, 0, 1},
            {1, 10, 10, 0}
        }, 4);
    }
}
