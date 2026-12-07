package com.example.coding.graphs.exercises;

/**
 * Min Cost to Connect All Points
 *
 * <p>You are given an array {@code points} representing integer coordinates of some points
 * on a 2D-plane, where {@code points[i] = [xi, yi]}.
 * The cost of connecting two points {@code [xi, yi]} and {@code [xj, yj]} is the Manhattan
 * distance between them: {@code |xi - xj| + |yi - yj|}.
 * Return the minimum cost to make all points connected. All points are connected if there
 * is exactly one simple path between any two points.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= points.length &lt;= 1000</li>
 *   <li>-10^6 &lt;= xi, yi &lt;= 10^6</li>
 *   <li>All pairs {@code (xi, yi)} are distinct.</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>Input: points = [[0,0],[2,2],[3,10],[5,2],[7,0]] -&gt; Output: 20</li>
 *   <li>Input: points = [[3,12],[-2,5],[-4,1]] -&gt; Output: 18</li>
 * </ul>
 *
 * <p>Technique: Minimum Spanning Tree (Prim's or Kruskal's algorithm).
 * (Graphs.md: "# Spanning Trees")
 */
public class MinCostToConnectAllPoints {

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
