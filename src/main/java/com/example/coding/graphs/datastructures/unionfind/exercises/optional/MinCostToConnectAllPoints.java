package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Min Cost to Connect All Points.
 *
 * <p>Problem: You are given an array {@code points} representing integer coordinates of some points
 * on a 2D-plane, where {@code points[i] = [xi, yi]}. The cost of connecting two points
 * {@code [xi, yi]} and {@code [xj, yj]} is the Manhattan distance {@code |xi - xj| + |yi - yj|}.
 * Return the minimum cost to make all points connected (exactly one simple path between any two points).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= points.length <= 1000}</li>
 *   <li>{@code -10^6 <= xi, yi <= 10^6}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
 * Output: 20
 * Explanation: Kruskal's MST selects [2,2]-[5,2] (3), [0,0]-[2,2] (4), [5,2]-[7,0] (4),
 * and [2,2]-[3,10] (9), connecting all 5 points with total cost 3 + 4 + 4 + 9 = 20.
 *
 * Input: points = [[3,12],[-2,5],[-4,1]]
 * Output: 18
 * Explanation: Pairwise distances are [-2,5]-[-4,1] = 6, [3,12]-[-2,5] = 12, and [3,12]-[-4,1] = 18;
 * picking the two smallest edges connects all 3 points with cost 6 + 12 = 18.
 * </pre>
 *
 * <p>Technique: Usages &gt; Kruskal's Minimum Spanning Tree (MST) Algorithm.
 */
public class MinCostToConnectAllPoints {

    /**
     * Computes the minimum Manhattan-distance MST weight connecting all points.
     *
     * @param points array of 2D coordinates {@code [x, y]}
     * @return minimum total connection cost
     */
    public static int minCostConnectPoints(int[][] points) {
        // TODO: Build weighted edges, sort by Manhattan distance, and run Kruskal's MST with Union-Find.
        return 0;
    }

    public static void main(String[] args) {
        check("Five points", new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}, 20);
        check("Three points with negatives", new int[][]{{3, 12}, {-2, 5}, {-4, 1}}, 18);
        check("Single point", new int[][]{{0, 0}}, 0);
        check("Two points", new int[][]{{0, 0}, {1, 1}}, 2);
        check("Collinear points", new int[][]{{0, 0}, {0, 3}, {0, 1}, {0, 6}}, 6);
    }

    private static void check(String name, int[][] points, int expected) {
        int actual = minCostConnectPoints(points);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (points=%s): expected=%d, actual=%d%n",
                status, name, Arrays.deepToString(points), expected, actual);
    }
}
