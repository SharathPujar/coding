package com.example.coding.graphs.datastructures.trie.exercises;

/**
 * Short Encoding of Words.
 *
 * <p>A valid encoding of an array of {@code words} is any reference string {@code s} and array
 * of indices {@code indices} such that {@code words.length == indices.length}, the reference
 * string {@code s} ends with the {@code '#'} character, and for each index {@code indices[i]},
 * the substring of {@code s} starting from {@code indices[i]} up to (but not including) the next
 * {@code '#'} character is equal to {@code words[i]}. Return the length of the shortest
 * reference string {@code s} possible of any valid encoding of {@code words}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= words.length <= 2000}</li>
 *   <li>{@code 1 <= words[i].length() <= 7}</li>
 *   <li>Words consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * words = ["time", "me", "bell"]
 * Output: 10  (encoded as "time#bell#", since "me" is a suffix of "time")
 *
 * words = ["t"]
 * Output: 2   (encoded as "t#")
 * </pre>
 *
 * <p>Technique: Reversed-Word Trie Leaf Compression (Trie.md - Usages: Data Compression).
 */
public class ShortEncodingOfWords {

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
