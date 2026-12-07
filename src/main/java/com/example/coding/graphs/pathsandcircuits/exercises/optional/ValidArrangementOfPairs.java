package com.example.coding.graphs.pathsandcircuits.exercises.optional;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Valid Arrangement of Pairs (Directed Eulerian Path with Arbitrary Start).
 *
 * <p>Problem: You are given a 0-indexed 2D integer array {@code pairs} where
 * {@code pairs[i] = [start_i, end_i]}. An arrangement of {@code pairs} is valid if for every
 * index {@code i} where {@code 1 <= i < pairs.length}, we have {@code end_{i-1} == start_i}.
 * Return any valid arrangement of {@code pairs}.
 *
 * <p>Note: The inputs are generated such that there exists a valid arrangement of {@code pairs}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= pairs.length <= 10^5}</li>
 *   <li>{@code pairs[i].length == 2}</li>
 *   <li>{@code 0 <= start_i, end_i <= 10^9}</li>
 *   <li>{@code start_i != end_i}</li>
 *   <li>No two pairs are exactly the same.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  pairs = [[5,1],[4,5],[11,9],[9,4]]
 * Output: [[11,9],[9,4],[4,5],[5,1]]
 * Explanation: Node 11 has outDegree - inDegree = 1 - 0 = 1 (start) and node 1 has in - out = 1 (end).
 *              Chaining end == next start from 11 gives [11,9] -> [9,4] -> [4,5] -> [5,1].
 *
 * Input:  pairs = [[1,3],[3,2],[2,1]]
 * Output: [[1,3],[3,2],[2,1]]  (any cyclic rotation is valid)
 * Explanation: Nodes 1, 2, and 3 each have inDegree == outDegree == 1, forming a directed cycle.
 *              Starting from any pair chains end == next start: [1,3] -> [3,2] -> [2,1].
 * </pre>
 *
 * <p>Technique practised: Directed Eulerian Path / Circuit using degree balance
 * ({@code outDegree - inDegree == 1} to locate the start node) and Hierholzer's algorithm
 * (from {@code PathsAndCircuits.md}, section "Eulerian Path -> Implementation").
 */
public class ValidArrangementOfPairs {

    /**
     * Returns any valid arrangement of {@code pairs} where each pair's end equals the next pair's start.
     *
     * @param pairs input array of directed edges {@code [start, end]}
     * @return rearranged array of pairs forming an Eulerian path/circuit
     */
    public static int[][] validArrangement(int[][] pairs) {
        // TODO: Build directed graph, find start node (outDeg - inDeg == 1), run Hierholzer's algorithm.
        return new int[0][0];
    }

    private static void verify(String name, int[][] inputPairs, int[][] actual) {
        boolean pass = isValidArrangement(inputPairs, actual);
        String expectedDesc = "valid arrangement of " + inputPairs.length + " pairs";
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected: " + expectedDesc
                + " | actual: " + Arrays.deepToString(actual));
    }

    private static boolean isValidArrangement(int[][] inputPairs, int[][] actual) {
        if (actual == null || actual.length != inputPairs.length) {
            return false;
        }
        Map<String, Integer> counts = new HashMap<>();
        for (int[] p : inputPairs) {
            String key = p[0] + "->" + p[1];
            counts.put(key, counts.getOrDefault(key, 0) + 1);
        }
        for (int i = 0; i < actual.length; i++) {
            int[] cur = actual[i];
            if (cur == null || cur.length != 2) {
                return false;
            }
            if (i > 0 && actual[i - 1][1] != cur[0]) {
                return false;
            }
            String key = cur[0] + "->" + cur[1];
            int rem = counts.getOrDefault(key, 0);
            if (rem == 0) {
                return false;
            }
            counts.put(key, rem - 1);
        }
        for (int rem : counts.values()) {
            if (rem != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // 1. Open Eulerian path (start node has out - in == 1)
        int[][] p1 = {{5, 1}, {4, 5}, {11, 9}, {9, 4}};
        verify("open_path", p1, validArrangement(p1));

        // 2. Eulerian circuit (all nodes have out == in)
        int[][] p2 = {{1, 3}, {3, 2}, {2, 1}};
        verify("eulerian_circuit", p2, validArrangement(p2));

        // 3. Branching Eulerian path (requires Hierholzer backtracking, not greedy single walk)
        int[][] p3 = {{1, 2}, {1, 3}, {2, 1}};
        verify("branching_path", p3, validArrangement(p3));

        // 4. Figure-eight circuit sharing a hub node
        int[][] p4 = {{0, 1}, {1, 2}, {2, 0}, {0, 3}, {3, 4}, {4, 0}};
        verify("figure_eight_circuit", p4, validArrangement(p4));

        // 5. Edge case: single pair with large coordinates
        int[][] p5 = {{1000000000, 999999999}};
        verify("single_pair", p5, validArrangement(p5));
    }
}
