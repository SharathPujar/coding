package com.example.coding.graphs.shortestpaths.exercises;

/**
 * Minimum Cost to Convert String I (LeetCode 2976).
 *
 * <p>You are given two 0-indexed strings {@code source} and {@code target}, both of length {@code n}
 * and consisting of lowercase English letters. You are also given two 0-indexed character arrays
 * {@code original} and {@code changed}, and an integer array {@code cost}, where {@code cost[i]}
 * represents the cost of changing the character {@code original[i]} to the character
 * {@code changed[i]}.
 *
 * <p>In one operation, you can pick a character in {@code source} and change it using one of the
 * allowed rules, paying the corresponding cost. Return the minimum total cost to convert
 * {@code source} to {@code target} using any number of operations, or {@code -1} if it is
 * impossible.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= source.length == target.length <= 10^5}</li>
 *   <li>{@code 1 <= cost.length == original.length == changed.length <= 2000}</li>
 *   <li>{@code 1 <= cost[i] <= 10^6}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * source = "abcd", target = "acbe",
 * original = ['a','b','c','c','e','d'], changed = ['b','c','b','e','b','e'], cost = [2,5,5,1,2,20] -> 28
 * source = "abcd", target = "abce", original = ['a'], changed = ['e'], cost = [10000] -> -1
 * </pre>
 *
 * <p>Technique: Floyd-Warshall all-pairs shortest paths on a 26-letter alphabet graph — see
 * {@code ShortestPaths.md}, section "Floyd-Warshall".
 */
public class MinimumCostToConvertString {

    public static long minimumCost(
            String source, String target, char[] original, char[] changed, int[] cost) {
        // TODO: Implement using Floyd-Warshall over the 26 lowercase English letters
        return 0L;
    }

    private static void check(String name, long expected, long actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("multi-step cheaper than direct edge", 28L,
                minimumCost("abcd", "acbe",
                        new char[]{'a', 'b', 'c', 'c', 'e', 'd'},
                        new char[]{'b', 'c', 'b', 'e', 'b', 'e'},
                        new int[]{2, 5, 5, 1, 2, 20}));

        check("chained conversion across 4 characters", 12L,
                minimumCost("aaaa", "bbbb",
                        new char[]{'a', 'c'},
                        new char[]{'c', 'b'},
                        new int[]{1, 2}));

        check("impossible conversion returns -1", -1L,
                minimumCost("abcd", "abce",
                        new char[]{'a'},
                        new char[]{'e'},
                        new int[]{10000}));

        check("equal strings cost 0", 0L,
                minimumCost("xyz", "xyz",
                        new char[]{'x'},
                        new char[]{'y'},
                        new int[]{5}));

        check("duplicate rules use minimum cost", 3L,
                minimumCost("a", "b",
                        new char[]{'a', 'a'},
                        new char[]{'b', 'b'},
                        new int[]{10, 3}));
    }
}
