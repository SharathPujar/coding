package com.example.coding.graphs.shortestpaths.exercises.must;

/**
 * Path With Minimum Effort (LeetCode 1631).
 *
 * <p>You are a hiker preparing for an upcoming hike. You are given {@code heights}, a 2D array of
 * size {@code rows x columns}, where {@code heights[row][col]} represents the height of cell
 * {@code (row, col)}. You start at the top-left cell {@code (0, 0)} and want to reach the
 * bottom-right cell {@code (rows - 1, columns - 1)}, moving up, down, left, or right.
 *
 * <p>A route's effort is the maximum absolute difference in heights between two consecutive cells
 * of the route. Return the minimum effort required to travel from the top-left cell to the
 * bottom-right cell.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= rows, columns <= 100}</li>
 *   <li>{@code 1 <= heights[i][j] <= 10^6}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: heights = [[1,2,2],[3,8,2],[5,3,5]]
 * Output: 2
 * Explanation: Route (0,0)->(1,0)->(2,0)->(2,1)->(2,2) visits heights [1, 3, 5, 3, 5]
 *              with step differences [2, 2, 2, 2], giving max effort 2 (better than 3 via top-right).
 *
 * Input: heights = [[1,2,3],[3,8,4],[5,3,5]]
 * Output: 1
 * Explanation: Route (0,0)->(0,1)->(0,2)->(1,2)->(2,2) visits heights [1, 2, 3, 4, 5]
 *              with step differences [1, 1, 1, 1], giving a minimum possible max effort of 1.
 * </pre>
 *
 * <p>Technique: Dijkstra's algorithm on a grid (min-max path relaxation with priority queue) — see
 * {@code ShortestPaths.md}, section "Dijkstra's".
 */
public class PathWithMinimumEffort {

    public static int minimumEffortPath(int[][] heights) {
        // TODO: Implement using Dijkstra's algorithm minimizing max edge weight along the path
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("3x3 grid prefers effort 2 route", 2,
                minimumEffortPath(new int[][]{{1, 2, 2}, {3, 8, 2}, {5, 3, 5}}));

        check("3x3 grid effort 1 route", 1,
                minimumEffortPath(new int[][]{{1, 2, 3}, {3, 8, 4}, {5, 3, 5}}));

        check("5x5 grid with zero-effort flat path", 0,
                minimumEffortPath(new int[][]{
                        {1, 2, 1, 1, 1},
                        {1, 2, 1, 2, 1},
                        {1, 2, 1, 2, 1},
                        {1, 2, 1, 2, 1},
                        {1, 1, 1, 2, 1}
                }));

        check("1x1 grid requires 0 effort", 0,
                minimumEffortPath(new int[][]{{7}}));

        check("1x4 single row", 9,
                minimumEffortPath(new int[][]{{1, 10, 6, 8}}));
    }
}
