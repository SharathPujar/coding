package com.example.coding.graphs.datastructures.trie.exercises.must;

import java.util.List;
import java.util.Objects;

/**
 * Implement Trie (Prefix Tree).
 *
 * <p>Design and execute a Trie supporting three operations:
 * <ul>
 *   <li>{@code "insert"}: Inserts {@code args[i]} into the trie.</li>
 *   <li>{@code "search"}: Returns {@code true} if {@code args[i]} was previously inserted,
 *       otherwise {@code false}.</li>
 *   <li>{@code "startsWith"}: Returns {@code true} if any previously inserted word starts
 *       with the prefix {@code args[i]}, otherwise {@code false}.</li>
 * </ul>
 * Collect and return the boolean results of all {@code "search"} and {@code "startsWith"}
 * operations in the order they appear.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code operations.length == args.length}</li>
 *   <li>Strings consist of lowercase English letters (and may be empty).</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * operations = ["insert", "search", "search", "startsWith", "insert", "search"]
 * args       = ["apple",  "apple",  "app",    "app",        "app",    "app"]
 * Output: [true, false, true, true]
 * Explanation: After inserting "apple", search("apple") is true, search("app") is false (prefix only),
 *   and startsWith("app") is true. After inserting "app", search("app") becomes true.
 *
 * operations = ["insert", "insert", "search", "startsWith", "search"]
 * args       = ["car",    "card",   "ca",     "card",       "cards"]
 * Output: [false, true, false]
 * Explanation: After inserting "car" and "card", "ca" is only a prefix so search("ca") is false,
 *   startsWith("card") is true, and "cards" is not in the trie so search("cards") is false.
 * </pre>
 *
 * <p>Technique: Basic Trie Node, Insert, and Search (Trie.md - Implementation: Node, Insert, Search).
 */
public class ImplementTrie {

    public static List<Boolean> executeOperations(String[] operations, String[] args) {
        // TODO: Implement Trie insert, search, and startsWith operations.
        return null;
    }

    private static void check(String name, List<Boolean> expected, List<Boolean> actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("basic insert/search/startsWith",
                List.of(true, false, true, true),
                executeOperations(
                        new String[]{"insert", "search", "search", "startsWith", "insert", "search"},
                        new String[]{"apple", "apple", "app", "app", "app", "app"}));

        check("empty trie queries",
                List.of(false, false, true),
                executeOperations(
                        new String[]{"search", "startsWith", "insert", "search"},
                        new String[]{"a", "a", "a", "a"}));

        check("overlapping words",
                List.of(false, true, true, false),
                executeOperations(
                        new String[]{"insert", "insert", "search", "search", "startsWith", "search"},
                        new String[]{"car", "card", "ca", "car", "card", "cards"}));

        check("empty string word",
                List.of(true, true, false),
                executeOperations(
                        new String[]{"insert", "search", "startsWith", "search"},
                        new String[]{"", "", "", "a"}));

        check("no operations",
                List.of(),
                executeOperations(new String[]{}, new String[]{}));
    }
}
