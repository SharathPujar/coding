package com.example.coding.graphs.datastructures.trie.exercises.optional;

/**
 * Maximum XOR of Two Numbers in an Array.
 *
 * <p>Given an integer array {@code nums}, return the maximum result of {@code nums[i] ^ nums[j]}
 * where {@code 0 <= i <= j < nums.length}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 2 * 10^5}</li>
 *   <li>{@code 0 <= nums[i] <= 2^31 - 1}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * nums = [3, 10, 5, 25, 2, 8]
 * Output: 28
 * Explanation: Pairing 5 (00101) and 25 (11001) yields 5 ^ 25 = 11100 (binary) = 28,
 *   which is the largest XOR across all pairs (i, j).
 *
 * nums = [5]
 * Output: 0
 * Explanation: Only index pair (0, 0) exists, and 5 ^ 5 = 0.
 * </pre>
 *
 * <p>Technique: Bitwise Trie Greedy Bit-Prefix Matching (Trie.md - Usages: Longest Prefix Matching).
 */
public class MaximumXorOfTwoNumbers {

    public static int findMaximumXor(int[] nums) {
        // TODO: Insert 31-bit representations into a binary Trie and greedily pick opposite bits.
        return -1;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("standard array",
                28,
                findMaximumXor(new int[]{3, 10, 5, 25, 2, 8}));

        check("larger mixed array",
                127,
                findMaximumXor(new int[]{14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70}));

        check("single element",
                0,
                findMaximumXor(new int[]{5}));

        check("all equal elements",
                0,
                findMaximumXor(new int[]{7, 7, 7}));

        check("powers of two with zero",
                12,
                findMaximumXor(new int[]{0, 1, 2, 4, 8}));
    }
}
