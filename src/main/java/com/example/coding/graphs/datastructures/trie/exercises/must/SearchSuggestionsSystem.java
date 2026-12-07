package com.example.coding.graphs.datastructures.trie.exercises.must;

import java.util.List;
import java.util.Objects;

/**
 * Search Suggestions System.
 *
 * <p>Given an array of distinct product names {@code products} and a string {@code searchWord},
 * design an autocomplete system that suggests at most three product names after each character
 * of {@code searchWord} is typed. Suggested products must share the current typed prefix and,
 * if more than three match, return the three lexicographically smallest names.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= products.length <= 1000}</li>
 *   <li>{@code 0 <= searchWord.length() <= 1000}</li>
 *   <li>All strings consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * products   = ["mobile", "mouse", "moneypot", "monitor", "mousepad"]
 * searchWord = "mouse"
 * Output: [
 *   ["mobile", "moneypot", "monitor"],
 *   ["mobile", "moneypot", "monitor"],
 *   ["mouse", "mousepad"],
 *   ["mouse", "mousepad"],
 *   ["mouse", "mousepad"]
 * ]
 * Explanation: For prefixes "m" and "mo", all 5 products match and the 3 smallest lexicographically
 *   are ["mobile", "moneypot", "monitor"]. For "mou", "mous", and "mouse", only ["mouse", "mousepad"] match.
 *
 * products   = ["havana"]
 * searchWord = "tatiana"
 * Output: [[], [], [], [], [], [], []]
 * Explanation: No product starts with "t", so all 7 typed prefixes ("t" through "tatiana")
 *   produce empty suggestion lists.
 * </pre>
 *
 * <p>Technique: Prefix Subtree Traversal / Sorted Prefix Caching in a Trie (Trie.md - Usages: Autocomplete Systems).
 */
public class SearchSuggestionsSystem {

    public static List<List<String>> suggestedProducts(String[] products, String searchWord) {
        // TODO: Build a Trie over products and collect up to 3 lexicographically smallest suggestions per prefix.
        return null;
    }

    private static void check(String name, List<List<String>> expected, List<List<String>> actual) {
        boolean pass = Objects.equals(expected, actual);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("standard autocomplete",
                List.of(
                        List.of("mobile", "moneypot", "monitor"),
                        List.of("mobile", "moneypot", "monitor"),
                        List.of("mouse", "mousepad"),
                        List.of("mouse", "mousepad"),
                        List.of("mouse", "mousepad")),
                suggestedProducts(
                        new String[]{"mobile", "mouse", "moneypot", "monitor", "mousepad"},
                        "mouse"));

        check("single exact product",
                List.of(
                        List.of("havana"),
                        List.of("havana"),
                        List.of("havana"),
                        List.of("havana"),
                        List.of("havana"),
                        List.of("havana")),
                suggestedProducts(new String[]{"havana"}, "havana"));

        check("no matching prefixes",
                List.of(List.of(), List.of(), List.of(), List.of(), List.of(), List.of(), List.of()),
                suggestedProducts(new String[]{"havana"}, "tatiana"));

        check("narrowing candidates",
                List.of(
                        List.of("baggage", "bags", "banner"),
                        List.of("baggage", "bags", "banner"),
                        List.of("baggage", "bags"),
                        List.of("bags")),
                suggestedProducts(new String[]{"bags", "baggage", "banner", "box", "cloths"}, "bags"));

        check("empty search word",
                List.of(),
                suggestedProducts(new String[]{"a", "b"}, ""));
    }
}
