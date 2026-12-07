package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Number of Operations to Make Network Connected.
 *
 * <p>Problem: There are {@code n} computers numbered from {@code 0} to {@code n - 1} connected by
 * ethernet cables {@code connections} forming a network where {@code connections[i] = [ai, bi]}
 * represents a connection between computers {@code ai} and {@code bi}. You can extract any
 * redundant cable between two connected computers and place it between any pair of disconnected
 * computers. Return the minimum number of operations needed to make all computers connected,
 * or {@code -1} if it is not possible.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 10^5}</li>
 *   <li>{@code 0 <= connections.length <= 10^5}</li>
 *   <li>{@code 0 <= ai, bi < n}, {@code ai != bi}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 4, connections = [[0,1],[0,2],[1,2]]
 * Output: 1
 * Explanation: Connections form {0,1,2} (with [1,2] redundant) and isolated {3}. Moving the extra
 * cable [1,2] to connect computer 3 merges the 2 components in 2 - 1 = 1 operation.
 *
 * Input: n = 6, connections = [[0,1],[0,2],[0,3],[1,2]]
 * Output: -1
 * Explanation: Connecting 6 computers requires at least n - 1 = 5 cables, but only 4 are provided.
 * </pre>
 *
 * <p>Technique: Usages &gt; Network Connectivity Problems.
 */
public class OperationsToMakeNetworkConnected {

    /**
     * Returns the minimum cable moves required to connect all n computers, or -1 if impossible.
     *
     * @param n           number of computers
     * @param connections existing ethernet cables {@code [a, b]}
     * @return minimum operations or {@code -1}
     */
    public static int makeConnected(int n, int[][] connections) {
        // TODO: Check connections.length >= n - 1, then count components with Union-Find (answer is components - 1).
        return 0;
    }

    public static void main(String[] args) {
        check("Four computers one redundant cable", 4, new int[][]{{0, 1}, {0, 2}, {1, 2}}, 1);
        check("Six computers two moves", 6, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}}, 2);
        check("Not enough cables", 6, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}}, -1);
        check("Already connected", 3, new int[][]{{0, 1}, {1, 2}}, 0);
        check("Single computer", 1, new int[][]{}, 0);
    }

    private static void check(String name, int n, int[][] connections, int expected) {
        int actual = makeConnected(n, connections);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (n=%d, connections=%s): expected=%d, actual=%d%n",
                status, name, n, Arrays.deepToString(connections), expected, actual);
    }
}
