package com.example.coding.graphs.datastructures.trie.exercises.must;

import java.util.List;
import java.util.Objects;

/**
 * Implement Trie (Prefix Tree).
 *
 * Design and execute a Trie supporting three operations:
 * - "insert": Inserts args[i] into the trie.
 * - "search": Returns true if args[i] was previously inserted,
 * otherwise false.
 * - "startsWith": Returns true if any previously inserted word starts
 * with the prefix args[i], otherwise false.
 * Collect and return the boolean results of all "search" and "startsWith"
 * operations in the order they appear.
 *
 * Constraints:
 * - operations.length == args.length
 * - Strings consist of lowercase English letters (and may be empty).
 *
 * Examples:
 * operations = ["insert", "search", "search", "startsWith", "insert", "search"]
 * args       = ["apple",  "apple",  "app",    "app",        "app",    "app"]
 * Output: [true, false, true, true]
 * Explanation: After inserting "apple", search("apple") is true, search("app") is false (prefix only),
 * and startsWith("app") is true. After inserting "app", search("app") becomes true.
 *
 * operations = ["insert", "insert", "search", "startsWith", "search"]
 * args       = ["car",    "card",   "ca",     "card",       "cards"]
 * Output: [false, true, false]
 * Explanation: After inserting "car" and "card", "ca" is only a prefix so search("ca") is false,
 * startsWith("card") is true, and "cards" is not in the trie so search("cards") is false.
 *
 * Technique: Basic Trie Node, Insert, and Search (Trie.md - Implementation: Node, Insert, Search).
 */
public class P01_ImplementTrie {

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
