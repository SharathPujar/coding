package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises.optional;

import java.util.Arrays;

/**
 * Traveling Salesman Problem (TSP)
 *
 * Given a weighted complete directed graph of n cities represented by an n x n
 * matrix graph where graph[i][j] is the cost to travel from city i to city
 * j, find the minimum cost of a tour that starts at city 0, visits every city
 * exactly once, and returns to city 0.
 *
 * Constraints:
 * - 1 <= n <= 16
 * - 0 <= graph[i][j] <= 10^5
 *
 * Examples:
 * Input: graph = [[0, 10, 15], [10, 0, 35], [15, 35, 0]]
 * Output: 60
 * Explanation: Tour 0 -> 1 -> 2 -> 0 costs graph[0][1] + graph[1][2] + graph[2][0] = 10 + 35 + 15 = 60
 * (its reverse 0 -> 2 -> 1 -> 0 also costs 60).
 *
 * Input: graph = [[0, 10, 15, 20], [10, 0, 35, 25], [15, 35, 0, 30], [20, 25, 30, 0]]
 * Output: 80
 * Explanation: Optimal tour 0 -> 1 -> 3 -> 2 -> 0 costs 10 + 25 + 30 + 15 = 80
 * (compared to 95 for 0 -> 1 -> 2 -> 3 -> 0 or 0 -> 2 -> 1 -> 3 -> 0).
 *
 * Technique practised: Bitmask DP over subset and last visited node (dp[mask][i])
 * (see BitManipulationBitmask.md - "Traveling Salesman Problem (TSP) - Bit Mask DP").
 */
public class P03_TravelingSalesmanProblem {

    public static int minTourCost(int[][] graph) {
        // TODO: Implement dp[mask][i] representing min cost to visit cities in mask ending at i.
        return 0;
    }

    private static void runTest(String name, int[][] graph, int expected) {
        int actual = minTourCost(graph);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | n=%d | expected=%d | actual=%d%n",
                status, name, graph.length, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Single city", new int[][]{{0}}, 0);
        runTest("Asymmetric 2 cities", new int[][]{{0, 7}, {12, 0}}, 19);
        runTest("Notes 3-city graph", new int[][]{
                {0, 10, 15},
                {10, 0, 35},
                {15, 35, 0}
        }, 60);
        runTest("Symmetric 4-city graph", new int[][]{
                {0, 10, 15, 20},
                {10, 0, 35, 25},
                {15, 35, 0, 30},
                {20, 25, 30, 0}
        }, 80);
        runTest("Asymmetric 3-city directed", new int[][]{
                {0, 1, 100},
                {100, 0, 2},
                {3, 100, 0}
        }, 6);
    }
}
