package com.example.coding.datastructures.hashtable.exercises.optional;

import java.util.ArrayList;
import java.util.List;

/**
 * Top K Frequent Words.
 *
 * <p>Given an array of strings {@code words} and an integer {@code k}, return the {@code k} most
 * frequent strings. Sort the answer by frequency from highest to lowest, breaking ties by
 * lexicographical order (smallest word first).
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= words.length &lt;= 500</li>
 *   <li>0 &lt;= k &lt;= number of unique words</li>
 *   <li>{@code words[i]} consists of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: words = ["i", "love", "leetcode", "i", "love", "coding"], k = 2
 * Output: ["i", "love"]
 * Explanation: Frequencies are "i": 2, "love": 2, "leetcode": 1, "coding": 1; "i" and
 * "love" tie for highest count (2) and are ordered alphabetically ("i" before "love").
 *
 * Input: words = ["the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"], k = 4
 * Output: ["the", "is", "sunny", "day"]
 * Explanation: Word counts are "the": 4, "is": 3, "sunny": 2, "day": 1; sorting from
 * highest to lowest frequency gives ["the", "is", "sunny", "day"].
 * </pre>
 *
 * <p>Technique: 8. Map + Heap Pattern (HashTable.md).
 */
public class TopKFrequentWords {

    public static List<String> topKFrequent(String[] words, int k) {
        // TODO: Count frequencies in a HashMap and rank using a PriorityQueue with tie-breaking.
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        check(
                "tie break alphabetically",
                topKFrequent(new String[] {"i", "love", "leetcode", "i", "love", "coding"}, 2),
                List.of("i", "love"));
        check(
                "distinct frequencies",
                topKFrequent(
                        new String[] {
                            "the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"
                        },
                        4),
                List.of("the", "is", "sunny", "day"));
        check(
                "all frequency one",
                topKFrequent(new String[] {"b", "a", "c"}, 2),
                List.of("a", "b"));
        check("empty input", topKFrequent(new String[0], 0), List.of());
    }

    private static void check(String name, List<String> actual, List<String> expected) {
        boolean pass = expected.equals(actual);
        String status = pass ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
