package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.bitmaskdp.exercises.optional;

/**
 * Minimum Cost Hamiltonian Path
 *
 * <p>You are given an {@code n x n} adjacency matrix {@code dist} representing a directed weighted
 * graph of {@code n} cities numbered {@code 0} to {@code n - 1}. Each entry {@code dist[u][v]} is a
 * non-negative integer cost to travel directly from city {@code u} to city {@code v}, or {@code -1}
 * if no direct road exists.
 *
 * <p>Starting at city {@code 0}, find the minimum total cost of a path that visits every city
 * {@code 0..n - 1} exactly once (ending at any city). Return {@code -1} if no such path exists.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 16}</li>
 *   <li>{@code dist[u][v] >= -1}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: dist = [[0,10,15,20],[10,0,35,25],[15,35,0,30],[20,25,30,0]]
 * Output: 65
 * Explanation: Path 0 -> 1 -> 3 -> 2 visits all cities 0..3 once with minimum cost
 *   dist[0][1] + dist[1][3] + dist[3][2] = 10 + 25 + 30 = 65 (next best is 70).
 *
 * Input: dist = [[0, 1, -1], [-1, 0, -1], [1, 1, 0]]
 * Output: -1
 * Explanation: Both dist[0][2] and dist[1][2] are -1, so city 2 has no incoming road
 *   from city 0 or city 1 and cannot be reached starting from city 0.
 * </pre>
 *
 * <p>Technique: Pattern B — Subsets plus last element / TSP path style (BitmaskDP.md — Section 4:
 * {@code dp[mask][last]} = minimum cost to visit the cities in {@code mask} starting at {@code 0}
 * and ending at {@code last}).
 */
public class MinimumCostHamiltonianPath {

    /**
     * Computes the minimum cost Hamiltonian path starting at city 0.
     *
     * @param dist n x n cost matrix (-1 indicates no edge)
     * @return minimum total cost to visit all cities once, or -1 if impossible
     */
    public static int minCostPath(int[][] dist) {
        // TODO: implement using Pattern B bitmask DP (dp[mask][last])
        return -1;
    }

    public static void main(String[] args) {
        int[][] notesExample = {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
        };
        check("notes 4-city example", 65, minCostPath(notesExample));

        check("single city", 0, minCostPath(new int[][] {{0}}));
        check("two cities", 5, minCostPath(new int[][] {{0, 5}, {8, 0}}));

        int[][] unreachable = {
            {0, 1, -1},
            {-1, 0, -1},
            {1, 1, 0}
        };
        check("unreachable city", -1, minCostPath(unreachable));

        int[][] nonGreedy = {
            {0, 1, 10},
            {-1, 0, 100},
            {5, 2, 0}
        };
        check("directed non-greedy", 12, minCostPath(nonGreedy));
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + " actual=" + actual);
    }
}
