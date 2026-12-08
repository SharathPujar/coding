package com.example.coding.graphs.shortestpaths.exercises.optional;

/**
 * Find the City With the Smallest Number of Neighbors at a Threshold Distance (LeetCode 1334).
 *
 * There are n cities numbered from 0 to n - 1. Given the array
 * edges where edges[i] = [from_i, to_i, weight_i] represents a bidirectional
 * weighted edge between cities from_i and to_i, and an integer
 * distanceThreshold, return the city with the smallest number of other cities that are
 * reachable through some path and whose distance is at most distanceThreshold.
 *
 * If there are multiple such cities, return the city with the greatest number.
 *
 * Constraints:
 * - 2 <= n <= 100
 * - 1 <= weight_i, distanceThreshold <= 10^4
 * - All pairs (from_i, to_i) are distinct
 *
 * Examples:
 * Input: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
 * Output: 3
 * Explanation: Reachable cities within distance 4: city 0 -> {1, 2} (2), city 1 -> {0, 2, 3} (3),
 * city 2 -> {0, 1, 3} (3), city 3 -> {1, 2} (2). Cities 0 and 3 tie at 2; return 3 (largest index).
 *
 * Input: n = 5, edges = [[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]], distanceThreshold = 2
 * Output: 0
 * Explanation: Reachable cities within distance 2: city 0 -> {1} (1), city 1 -> {0, 4} (2),
 * city 2 -> {3, 4} (2), city 3 -> {2, 4} (2), city 4 -> {1, 2, 3} (3). City 0 has the fewest (1).
 *
 * Technique: Floyd-Warshall all-pairs shortest paths — see ShortestPaths.md, section
 * "Floyd-Warshall".
 */
public class P02_FindCityWithSmallestNeighbors {

    public static int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // TODO: Implement using Floyd-Warshall all-pairs shortest paths
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("tie-break selects largest city index", 3,
                findTheCity(4, new int[][]{{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}}, 4));

        check("unique smallest reachable set", 0,
                findTheCity(5,
                        new int[][]{{0, 1, 2}, {0, 4, 8}, {1, 2, 3}, {1, 4, 2}, {2, 3, 1}, {3, 4, 1}},
                        2));

        check("threshold smaller than all edges", 2,
                findTheCity(3, new int[][]{{0, 1, 5}, {1, 2, 5}}, 2));

        check("no edges picks highest index", 3,
                findTheCity(4, new int[][]{}, 10));
    }
}
