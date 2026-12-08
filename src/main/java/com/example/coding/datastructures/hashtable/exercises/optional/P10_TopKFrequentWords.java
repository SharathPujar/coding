package com.example.coding.datastructures.hashtable.exercises.optional;

import java.util.ArrayList;
import java.util.List;

/**
 * Top K Frequent Words.
 *
 * Given an array of strings words and an integer k, return the k most
 * frequent strings. Sort the answer by frequency from highest to lowest, breaking ties by
 * lexicographical order (smallest word first).
 *
 * Constraints:
 * - 0 <= words.length <= 500
 * - 0 <= k <= number of unique words
 * - words[i] consists of lowercase English letters.
 *
 * Examples:
 * Input: words = ["i", "love", "leetcode", "i", "love", "coding"], k = 2
 * Output: ["i", "love"]
 * Explanation: Frequencies are "i": 2, "love": 2, "leetcode": 1, "coding": 1; "i" and
 * "love" tie for highest count (2) and are ordered alphabetically ("i" before "love").
 *
 * Input: words = ["the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"], k = 4
 * Output: ["the", "is", "sunny", "day"]
 * Explanation: Word counts are "the": 4, "is": 3, "sunny": 2, "day": 1; sorting from
 * highest to lowest frequency gives ["the", "is", "sunny", "day"].
 *
 * Technique: 8. Map + Heap Pattern (HashTable.md).
 */
public class P10_TopKFrequentWords {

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
