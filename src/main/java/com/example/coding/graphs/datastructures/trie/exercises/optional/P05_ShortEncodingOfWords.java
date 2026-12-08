package com.example.coding.graphs.datastructures.trie.exercises.optional;

/**
 * Short Encoding of Words.
 *
 * A valid encoding of an array of words is any reference string s and array
 * of indices indices such that words.length == indices.length, the reference
 * string s ends with the '#' character, and for each index indices[i],
 * the substring of s starting from indices[i] up to (but not including) the next
 * '#' character is equal to words[i]. Return the length of the shortest
 * reference string s possible of any valid encoding of words.
 *
 * Constraints:
 * - 1 <= words.length <= 2000
 * - 1 <= words[i].length() <= 7
 * - Words consist of lowercase English letters.
 *
 * Examples:
 * words = ["time", "me", "bell"]
 * Output: 10
 * Explanation: "me" is a suffix of "time", so "time#bell#" (length 10) encodes all three words
 * using indices [0, 2, 5].
 *
 * words = ["t"]
 * Output: 2
 * Explanation: Only one word exists, so the shortest encoding is "t#" (length 2, indices = [0]).
 *
 * Technique: Reversed-Word Trie Leaf Compression (Trie.md - Usages: Data Compression).
 */
public class P05_ShortEncodingOfWords {

    public static int minimumLengthEncoding(String[] words) {
        // TODO: Insert reversed words into a Trie and sum (length + 1) for every leaf word.
        return -1;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("shared suffix compression",
                10,
                minimumLengthEncoding(new String[]{"time", "me", "bell"}));

        check("single word",
                2,
                minimumLengthEncoding(new String[]{"t"}));

        check("duplicate words",
                5,
                minimumLengthEncoding(new String[]{"time", "time", "time"}));

        check("nested suffix chain",
                5,
                minimumLengthEncoding(new String[]{"e", "me", "ime", "time"}));

        check("disjoint words",
                9,
                minimumLengthEncoding(new String[]{"ab", "cd", "ef"}));
    }
}
