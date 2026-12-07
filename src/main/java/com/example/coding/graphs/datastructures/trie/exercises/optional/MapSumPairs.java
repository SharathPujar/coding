package com.example.coding.graphs.datastructures.trie.exercises.optional;

import java.util.List;
import java.util.Objects;

/**
 * Map Sum Pairs.
 *
 * <p>Design a prefix-indexed key-value store supporting two operations:
 * <ul>
 *   <li>{@code "insert"}: Inserts the pair {@code (keys[i], values[i])}. If {@code keys[i]}
 *       already existed, its value is overwritten by {@code values[i]}.</li>
 *   <li>{@code "sum"}: Computes the sum of all stored values whose keys start with the prefix
 *       {@code keys[i]}.</li>
 * </ul>
 * Collect and return the integer results of all {@code "sum"} operations in order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code operations.length == keys.length == values.length}</li>
 *   <li>Keys and prefixes consist of lowercase English letters (and may be empty).</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * operations = ["insert", "sum", "insert", "sum"]
 * keys       = ["apple",  "ap",  "app",    "ap"]
 * values     = [3,        0,     2,        0]
 * Output: [3, 5]
 * Explanation: insert("apple", 3) stores 3, so sum("ap") returns 3. Next, insert("app", 2) adds
 *   another key under prefix "ap", so sum("ap") returns 3 + 2 = 5.
 * </pre>
 *
 * <p>Technique: Prefix-Indexed Trie with Aggregated Node Weights (Trie.md - Usages: Search Engine Indexing).
 */
public class MapSumPairs {

    public static List<Integer> executeOperations(String[] operations, String[] keys, int[] values) {
        // TODO: Maintain a Trie storing prefix sums (handling key overwrites) and answer sum queries.
        return null;
    }

    private static void check(String name, List<Integer> expected, List<Integer> actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("basic insert and prefix sum",
                List.of(3, 5),
                executeOperations(
                        new String[]{"insert", "sum", "insert", "sum"},
                        new String[]{"apple", "ap", "app", "ap"},
                        new int[]{3, 0, 2, 0}));

        check("overwrite existing key",
                List.of(3, 7),
                executeOperations(
                        new String[]{"insert", "sum", "insert", "insert", "sum"},
                        new String[]{"apple", "ap", "app", "apple", "ap"},
                        new int[]{3, 0, 2, 5, 0}));

        check("missing prefix",
                List.of(0, 10),
                executeOperations(
                        new String[]{"insert", "sum", "sum"},
                        new String[]{"banana", "ap", "ban"},
                        new int[]{10, 0, 0}));

        check("empty prefix sums all keys",
                List.of(10),
                executeOperations(
                        new String[]{"insert", "insert", "sum"},
                        new String[]{"a", "b", ""},
                        new int[]{4, 6, 0}));
    }
}
