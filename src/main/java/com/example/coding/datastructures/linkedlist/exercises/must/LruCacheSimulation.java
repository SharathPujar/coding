package com.example.coding.datastructures.linkedlist.exercises.must;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Problem: LRU Cache
 *
 * <p>Design and simulate a Least Recently Used (LRU) Cache with a positive {@code capacity} that
 * supports {@code get(key)} and {@code put(key, value)} in O(1) average time complexity:
 * <ul>
 *   <li>{@code get(key)}: Return the value of the key if it exists in the cache, otherwise {@code -1}.
 *       Mark the accessed key as most recently used.</li>
 *   <li>{@code put(key, value)}: Update the value of the key if it exists, or insert the key-value
 *       pair. If inserting causes the number of keys to exceed {@code capacity}, evict the least
 *       recently used key first.</li>
 * </ul>
 *
 * <p>Given {@code capacity}, an array {@code operations} containing {@code "get"} or {@code "put"},
 * and corresponding {@code args} ({@code [key]} for {@code "get"}, {@code [key, value]} for
 * {@code "put"}), return a {@code List<Integer>} with one entry per operation ({@code null} for
 * {@code "put"}, and the returned integer for {@code "get"}).
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 <= capacity <= 3000</li>
 *   <li>0 <= key <= 10^4, 0 <= value <= 10^5</li>
 * </ul>
 *
 * <p>Example:
 * <ul>
 *   <li>Input: capacity = 2, ops = ["put","put","get","put","get","put","get","get","get"],
 *       args = [[1,1],[2,2],[1],[3,3],[2],[4,4],[1],[3],[4]]<br>
 *       Output: [null, null, 1, null, -1, null, -1, 3, 4]<br>
 *       Explanation: put(1,1) and put(2,2) fill cache {1, 2}; get(1) returns 1 and makes 2 LRU, so put(3,3) evicts 2 (get(2) -> -1). Next, put(4,4) evicts 1 (get(1) -> -1), leaving {3, 4} (get(3) -> 3, get(4) -> 4).</li>
 * </ul>
 *
 * <p>Technique practised: Design — Doubly Linked List + HashMap for O(1) Eviction &amp; Recency
 * (see {@code LinkedList.md}, section "Patterns > Design > LRU Cache").
 */
public class LruCacheSimulation {

    /**
     * Executes a sequence of {@code "get"} and {@code "put"} operations on an LRU Cache of the
     * given capacity and returns the per-operation outputs.
     *
     * @param capacity   maximum number of entries the cache can hold
     * @param operations array of operation names ({@code "get"} or {@code "put"})
     * @param args       arguments for each operation ({@code [key]} or {@code [key, value]})
     * @return list of outputs ({@code null} for {@code "put"}, integer result for {@code "get"})
     */
    public static List<Integer> simulateLruCache(int capacity, String[] operations, int[][] args) {
        // TODO: Implement an O(1) LRU cache using a HashMap and a Doubly Linked List with dummy head/tail
        return List.of();
    }

    public static void main(String[] args) {
        runTest("standard eviction sequence",
                2,
                new String[]{"put", "put", "get", "put", "get", "put", "get", "get", "get"},
                new int[][]{{1, 1}, {2, 2}, {1}, {3, 3}, {2}, {4, 4}, {1}, {3}, {4}},
                Arrays.asList(null, null, 1, null, -1, null, -1, 3, 4));

        runTest("update promotes to MRU",
                2,
                new String[]{"put", "put", "put", "put", "get", "get"},
                new int[][]{{2, 1}, {1, 1}, {2, 3}, {4, 1}, {1}, {2}},
                Arrays.asList(null, null, null, null, -1, 3));

        runTest("capacity one",
                1,
                new String[]{"put", "get", "put", "get", "get"},
                new int[][]{{1, 10}, {1}, {2, 20}, {1}, {2}},
                Arrays.asList(null, 10, null, -1, 20));

        runTest("get on empty cache",
                2,
                new String[]{"get"},
                new int[][]{{42}},
                Arrays.asList(-1));
    }

    private static void runTest(String name, int capacity, String[] ops, int[][] params, List<Integer> expected) {
        List<Integer> actual = simulateLruCache(capacity, ops, params);
        boolean passed = Objects.equals(expected, actual);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                passed ? "PASS" : "FAIL", name, expected, actual);
    }
}
