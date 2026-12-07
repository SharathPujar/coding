package com.example.coding.problemsolving.dynamicprogramming.categories.dpontrees.exercises.optional;

/**
 * Minimum Vertex Cover on a Tree.
 *
 * <p>Given an undirected tree with {@code n} vertices labeled {@code 0} to {@code n - 1}
 * and {@code n - 1} edges, find the minimum size of a vertex cover. A vertex cover is
 * a subset of vertices such that every edge in the tree has at least one endpoint in
 * the subset.</p>
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 10^5</li>
 *   <li>edges.length == n - 1</li>
 * </ul>
 * </p>
 *
 * <p>Examples:
 * <pre>
 * Input:  n = 4, edges = [[0, 1], [1, 2], [2, 3]]
 * Output: 2
 * Explanation: This is a path 0 - 1 - 2 - 3 with 3 edges; no single vertex touches all 3 edges.
 *              Selecting {1, 2} (or {0, 2} / {1, 3}) covers every edge [0,1], [1,2], and [2,3] with minimum size 2.
 *
 * Input:  n = 5, edges = [[0, 1], [0, 2], [0, 3], [0, 4]]
 * Output: 1
 * Explanation: Node 0 is the center of a star graph and an endpoint of every edge [0,1], [0,2], [0,3], [0,4], so {0} covers all edges.
 * </pre>
 * </p>
 *
 * <p>Technique: Pattern 2 - Take or skip (flag = is this node chosen)
 * (see {@code DPOnTrees.md}, section "Pattern 2: Take or skip (flag = is this node chosen)").</p>
 */
public class MinimumVertexCoverTree {

    public static int minVertexCover(int n, int[][] edges) {
        // TODO: Compute dp[u][0] (skip u, must take all children) and dp[u][1] (take u, children optional).
        return 0;
    }

    private static void runTest(String name, int n, int[][] edges, int expected) {
        int actual = minVertexCover(n, edges);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        runTest("Single vertex", 1, new int[][]{}, 0);
        runTest("Single edge", 2, new int[][]{{0, 1}}, 1);
        runTest("Path of 4 nodes", 4, new int[][]{{0, 1}, {1, 2}, {2, 3}}, 2);
        runTest("Star graph", 5, new int[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}}, 1);
        runTest("Complete binary tree of 7 nodes", 7, new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}}, 2);
        runTest("Branching tree", 6, new int[][]{{0, 1}, {1, 2}, {1, 3}, {3, 4}, {3, 5}}, 2);
    }
}
