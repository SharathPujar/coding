package com.example.coding.graphs.exercises.must;

/**
 * Min Cost to Connect All Points
 *
 * You are given an array points representing integer coordinates of some points
 * on a 2D-plane, where points[i] = [xi, yi].
 * The cost of connecting two points [xi, yi] and [xj, yj] is the Manhattan
 * distance between them: |xi - xj| + |yi - yj|.
 * Return the minimum cost to make all points connected. All points are connected if there
 * is exactly one simple path between any two points.
 *
 * Constraints:
 * - 1 <= points.length <= 1000
 * - -10^6 <= xi, yi <= 10^6
 * - All pairs (xi, yi) are distinct.
 *
 * Examples:
 * Input: points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
 * Output: 20
 * Explanation: Connect [0,0]-[2,2] (cost 4), [2,2]-[5,2] (cost 3), [5,2]-[7,0] (cost 4),
 * and [2,2]-[3,10] (cost 9) to form an MST of total cost 4 + 3 + 4 + 9 = 20.
 *
 * Input: points = [[3,12],[-2,5],[-4,1]]
 * Output: 18
 * Explanation: Manhattan distances are [3,12]-[-2,5] = 12, [-2,5]-[-4,1] = 6, and
 * [3,12]-[-4,1] = 18; the MST picks the two smallest edges for cost 12 + 6 = 18.
 *
 * Technique: Minimum Spanning Tree (Prim's or Kruskal's algorithm).
 * (Graphs.md: "# Spanning Trees")
 */
public class P03_MinCostToConnectAllPoints {

    public static int minCostConnectPoints(int[][] points) {
        // TODO: Compute the Minimum Spanning Tree cost using Prim's or Kruskal's algorithm.
        return 0;
    }

    private static void runTest(String name, int[][] points, int expected) {
        int actual = minCostConnectPoints(points);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s - %s: expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Five points", new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}, 20);
        runTest("Three points", new int[][]{{3, 12}, {-2, 5}, {-4, 1}}, 18);
        runTest("Single point", new int[][]{{0, 0}}, 0);
        runTest("Two points", new int[][]{{0, 0}, {1, 1}}, 2);
        runTest("Unit square", new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 1}}, 3);
    }
}
