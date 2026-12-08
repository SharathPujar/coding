package com.example.coding.graphs.spanningtrees.exercises.optional;

/**
 * Min Cost to Connect All Points (LeetCode 1584).
 *
 * You are given an array points representing integer coordinates of some points on a
 * 2D-plane, where points[i] = [xi, yi].
 *
 * The cost of connecting two points [xi, yi] and [xj, yj] is the Manhattan
 * distance between them: |xi - xj| + |yi - yj|.
 *
 * Return the minimum cost to make all points connected. All points are connected if there is
 * exactly one simple path between any two points.
 *
 * Constraints:
 * - 1 <= points.length <= 1000
 * - -10^6 <= xi, yi <= 10^6
 *
 * Examples:
 * Input: points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
 * Output: 20
 * Explanation: Connect [0,0]-[2,2] (|0-2|+|0-2|=4), [2,2]-[5,2] (3), [5,2]-[7,0] (4), and
 * [2,2]-[3,10] (9), giving a total MST cost of 4 + 3 + 4 + 9 = 20.
 *
 * Input: points = [[3,12],[-2,5],[-4,1]]
 * Output: 18
 * Explanation: Pairwise Manhattan distances are [3,12]-[-2,5] = 12, [-2,5]-[-4,1] = 6, and
 * [3,12]-[-4,1] = 18; picking the two cheapest edges gives 12 + 6 = 18.
 *
 * Technique: Prim's Algorithm on a dense implicit graph (see SpanningTrees.md ->
 * "Prim’s Algorithm").
 */
public class P04_MinCostToConnectAllPoints {

    /**
     * Computes the minimum Manhattan-distance spanning tree cost connecting all points.
     *
     * @param points 2D coordinates [x, y] of each point
     * @return minimum total cost to connect all points
     */
    public static int minCostConnectPoints(int[][] points) {
        // TODO: Use Prim's algorithm (priority queue or O(n^2) min-weight array) to grow the MST.
        return 0;
    }

    public static void main(String[] args) {
        verify("Example 1", 20,
                minCostConnectPoints(new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}));
        verify("Example 2", 18,
                minCostConnectPoints(new int[][]{{3, 12}, {-2, 5}, {-4, 1}}));
        verify("Single point", 0,
                minCostConnectPoints(new int[][]{{0, 0}}));
        verify("Four points", 4,
                minCostConnectPoints(new int[][]{{0, 0}, {1, 1}, {1, 0}, {-1, 1}}));
        verify("Duplicate and negative points", 40,
                minCostConnectPoints(new int[][]{{-10, -10}, {-10, -10}, {10, 10}}));
    }

    private static void verify(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }
}
