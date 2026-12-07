package com.example.coding.graphs.datastructures.unionfind.exercises.must;

import java.util.Arrays;

/**
 * Number of Provinces.
 *
 * <p>Problem: There are {@code n} cities. Some of them are connected, while some are not.
 * You are given an {@code n x n} adjacency matrix {@code isConnected} where {@code isConnected[i][j] = 1}
 * if the {@code i}-th city and the {@code j}-th city are directly connected, and {@code 0} otherwise.
 * A province is a group of directly or indirectly connected cities. Return the total number of provinces.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 200}</li>
 *   <li>{@code isConnected[i][j]} is {@code 0} or {@code 1}</li>
 *   <li>{@code isConnected[i][i] == 1} and {@code isConnected[i][j] == isConnected[j][i]}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: isConnected = [[1,1,0],[1,1,0],[0,0,1]]
 * Output: 2
 * Explanation: isConnected[0][1] = 1 merges cities 0 and 1 into province {0,1}, while city 2 has no
 * edges to others and forms province {2}, giving 2 provinces.
 *
 * Input: isConnected = [[1,0,0],[0,1,0],[0,0,1]]
 * Output: 3
 * Explanation: No off-diagonal entry is 1, so cities 0, 1, and 2 remain three isolated provinces.
 * </pre>
 *
 * <p>Technique: Usages &gt; Connected Components in a Graph.
 */
public class NumberOfProvinces {

    /**
     * Returns the number of provinces (connected components) in the adjacency matrix.
     *
     * @param isConnected symmetric n x n adjacency matrix
     * @return total number of provinces
     */
    public static int findCircleNum(int[][] isConnected) {
        // TODO: Union pairs (i, j) where isConnected[i][j] == 1 and count disjoint sets.
        return 0;
    }

    public static void main(String[] args) {
        check("Two provinces", new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}, 2);
        check("All isolated", new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}, 3);
        check("All connected", new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}, 1);
        check("Single city", new int[][]{{1}}, 1);
        check("Chain of four", new int[][]{
                {1, 1, 0, 0},
                {1, 1, 1, 0},
                {0, 1, 1, 1},
                {0, 0, 1, 1}
        }, 1);
    }

    private static void check(String name, int[][] isConnected, int expected) {
        int actual = findCircleNum(isConnected);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (matrix=%s): expected=%d, actual=%d%n",
                status, name, Arrays.deepToString(isConnected), expected, actual);
    }
}
