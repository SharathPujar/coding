package com.example.coding.graphs.shortestpaths.exercises.optional;

/**
 * Find the City With the Smallest Number of Neighbors at a Threshold Distance (LeetCode 1334).
 *
 * <p>There are {@code n} cities numbered from {@code 0} to {@code n - 1}. Given the array
 * {@code edges} where {@code edges[i] = [from_i, to_i, weight_i]} represents a bidirectional
 * weighted edge between cities {@code from_i} and {@code to_i}, and an integer
 * {@code distanceThreshold}, return the city with the smallest number of other cities that are
 * reachable through some path and whose distance is at most {@code distanceThreshold}.
 *
 * <p>If there are multiple such cities, return the city with the greatest number.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 2 <= n <= 100}</li>
 *   <li>{@code 1 <= weight_i, distanceThreshold <= 10^4}</li>
 *   <li>All pairs {@code (from_i, to_i)} are distinct</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
 * Output: 3
 * Explanation: Reachable cities within distance 4: city 0 -> {1, 2} (2), city 1 -> {0, 2, 3} (3),
 *              city 2 -> {0, 1, 3} (3), city 3 -> {1, 2} (2). Cities 0 and 3 tie at 2; return 3 (largest index).
 *
 * Input: n = 5, edges = [[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]], distanceThreshold = 2
 * Output: 0
 * Explanation: Reachable cities within distance 2: city 0 -> {1} (1), city 1 -> {0, 4} (2),
 *              city 2 -> {3, 4} (2), city 3 -> {2, 4} (2), city 4 -> {1, 2, 3} (3). City 0 has the fewest (1).
 * </pre>
 *
 * <p>Technique: Floyd-Warshall all-pairs shortest paths — see {@code ShortestPaths.md}, section
 * "Floyd-Warshall".
 */
public class FindCityWithSmallestNeighbors {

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
