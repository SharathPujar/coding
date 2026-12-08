package com.example.coding.graphs.shortestpaths.exercises.optional;

/**
 * Minimum Cost to Convert String I (LeetCode 2976).
 *
 * You are given two 0-indexed strings source and target, both of length n
 * and consisting of lowercase English letters. You are also given two 0-indexed character arrays
 * original and changed, and an integer array cost, where cost[i]
 * represents the cost of changing the character original[i] to the character
 * changed[i].
 *
 * In one operation, you can pick a character in source and change it using one of the
 * allowed rules, paying the corresponding cost. Return the minimum total cost to convert
 * source to target using any number of operations, or -1 if it is
 * impossible.
 *
 * Constraints:
 * - 1 <= source.length == target.length <= 10^5
 * - 1 <= cost.length == original.length == changed.length <= 2000
 * - 1 <= cost[i] <= 10^6
 *
 * Examples:
 * Input: source = "abcd", target = "acbe",
 * original = ['a','b','c','c','e','d'], changed = ['b','c','b','e','b','e'], cost = [2,5,5,1,2,20]
 * Output: 28
 * Explanation: Index 0 ('a'->'a'): 0; index 1 ('b'->'c'): 5; index 2 ('c'->'b'): 3 via 'c'->'e'->'b'
 * (1 + 2 = 3, cheaper than direct 5); index 3 ('d'->'e'): 20. Total = 0 + 5 + 3 + 20 = 28.
 *
 * Input: source = "abcd", target = "abce", original = ['a'], changed = ['e'], cost = [10000]
 * Output: -1
 * Explanation: Indices 0..2 already match, but index 3 requires 'd' -> 'e' and no path from 'd'
 * to 'e' exists using the single rule 'a' -> 'e', so conversion is impossible (-1).
 *
 * Technique: Floyd-Warshall all-pairs shortest paths on a 26-letter alphabet graph — see
 * ShortestPaths.md, section "Floyd-Warshall".
 */
public class P03_MinimumCostToConvertString {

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
