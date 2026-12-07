package com.example.coding.graphs.datastructures.trie.exercises.optional;

import java.util.List;
import java.util.Objects;

/**
 * Design Add and Search Words Data Structure.
 *
 * <p>Execute a sequence of {@code "addWord"} and {@code "search"} operations on a Trie-backed
 * word dictionary:
 * <ul>
 *   <li>{@code "addWord"}: Adds {@code args[i]} to the dictionary.</li>
 *   <li>{@code "search"}: Returns {@code true} if any word in the dictionary matches
 *       {@code args[i]}, where {@code '.'} may match any single lowercase letter.</li>
 * </ul>
 * Collect and return the boolean results of all {@code "search"} operations in order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code operations.length == args.length}</li>
 *   <li>Added words consist of lowercase English letters {@code 'a'-'z'}.</li>
 *   <li>Search patterns consist of {@code 'a'-'z'} and {@code '.'}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * operations = ["addWord", "addWord", "addWord", "search", "search", "search", "search"]
 * args       = ["bad",     "dad",     "mad",     "pad",    "bad",    ".ad",    "b.."]
 * Output: [false, true, true, true]
 * Explanation: After adding "bad", "dad", and "mad", "pad" has no match (false), "bad" matches
 *   exactly (true), ".ad" matches "bad"/"dad"/"mad" (true), and "b.." matches "bad" (true).
 *
 * operations = ["addWord", "addWord", "search", "search", "search"]
 * args       = ["a",       "ab",      ".",      "..",     "..."]
 * Output: [true, true, false]
 * Explanation: "." matches the 1-letter word "a" (true), ".." matches the 2-letter word "ab" (true),
 *   and "..." matches nothing because no 3-letter word was added (false).
 * </pre>
 *
 * <p>Technique: Trie Insertion and Backtracking Search over Edges (Trie.md - Implementation: Node, Insert, Search).
 */
public class WildcardWordDictionary {

    public static List<Boolean> executeOperations(String[] operations, String[] args) {
        // TODO: Implement Trie with wildcard '.' DFS search.
        return null;
    }

    private static void check(String name, List<Boolean> expected, List<Boolean> actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("standard wildcard queries",
                List.of(false, true, true, true),
                executeOperations(
                        new String[]{"addWord", "addWord", "addWord", "search", "search", "search", "search"},
                        new String[]{"bad", "dad", "mad", "pad", "bad", ".ad", "b.."}));

        check("length and all-dot patterns",
                List.of(true, true, false, true),
                executeOperations(
                        new String[]{"addWord", "addWord", "search", "search", "search", "search"},
                        new String[]{"a", "ab", ".", "..", "...", "a."}));

        check("empty dictionary",
                List.of(false, false),
                executeOperations(
                        new String[]{"search", "search"},
                        new String[]{"a", "."}));

        check("branching wildcard backtrack",
                List.of(true, true, false),
                executeOperations(
                        new String[]{"addWord", "addWord", "search", "search", "search"},
                        new String[]{"cat", "dog", ".o.", ".at", "c.g"}));
    }
}
