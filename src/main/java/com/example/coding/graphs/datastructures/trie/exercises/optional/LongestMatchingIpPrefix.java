package com.example.coding.graphs.datastructures.trie.exercises.optional;

import java.util.Arrays;

/**
 * Longest Matching IP Prefix.
 *
 * <p>Given a routing table of binary IP address {@code prefixes} (strings of {@code '0'} and
 * {@code '1'}) and an array of incoming binary IP {@code queries}, find the longest prefix in
 * {@code prefixes} that matches the beginning of each query. If no prefix matches a query,
 * return {@code ""} for that query.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= prefixes.length <= 10^4}</li>
 *   <li>{@code 0 <= queries.length <= 10^4}</li>
 *   <li>Strings consist solely of characters {@code '0'} and {@code '1'}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * prefixes = ["0", "110", "1101", "10"]
 * queries  = ["110101", "110000", "10111", "010", "11100"]
 * Output: ["1101", "110", "10", "0", ""]
 * Explanation: "110101" matches both "110" and "1101" (longest "1101"); "110000" matches "110";
 *   "10111" matches "10"; "010" matches "0"; "11100" matches no prefix in the table ("").
 *
 * prefixes = ["", "101"]
 * queries  = ["101", "100", "0"]
 * Output: ["101", "", ""]
 * Explanation: "101" matches both "" and "101" (longest "101"), whereas "100" and "0" diverge
 *   from "101" and fall back to the empty default prefix "".
 * </pre>
 *
 * <p>Technique: Binary Trie Traversal Tracking Deepest Word-End Match (Trie.md - Usages: Longest Prefix Matching, IP Routing).
 */
public class LongestMatchingIpPrefix {

    public static String[] matchLongestPrefixes(String[] prefixes, String[] queries) {
        // TODO: Store binary prefixes in a Trie and track the deepest matched prefix for each query.
        return null;
    }

    private static void check(String name, String[] expected, String[] actual) {
        boolean pass = Arrays.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + Arrays.toString(expected)
                + ", actual=" + Arrays.toString(actual));
    }

    public static void main(String[] args) {
        check("standard routing table",
                new String[]{"1101", "110", "10", "0", ""},
                matchLongestPrefixes(
                        new String[]{"0", "110", "1101", "10"},
                        new String[]{"110101", "110000", "10111", "010", "11100"}));

        check("default empty route fallback",
                new String[]{"101", "", ""},
                matchLongestPrefixes(
                        new String[]{"", "101"},
                        new String[]{"101", "100", "0"}));

        check("query shorter than prefix",
                new String[]{"", "1010"},
                matchLongestPrefixes(
                        new String[]{"1010"},
                        new String[]{"101", "1010"}));

        check("empty routing table",
                new String[]{""},
                matchLongestPrefixes(
                        new String[]{},
                        new String[]{"0101"}));

        check("no queries",
                new String[]{},
                matchLongestPrefixes(
                        new String[]{"0", "1"},
                        new String[]{}));
    }
}
