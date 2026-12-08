package com.example.coding.graphs.traversal.exercises.must;

import java.util.List;

/**
 * Word Ladder
 *
 * A transformation sequence from word beginWord to word endWord using a
 * dictionary wordList is a sequence of words
 * beginWord -> s1 -> s2 -> ... -> sk such that:
 * - Every adjacent pair of words differs by a single letter.
 * - Every si for 1 <= i <= k is in wordList. Note that
 * beginWord does not need to be in wordList.
 * - sk == endWord.
 *
 * Given two words, beginWord and endWord, and a dictionary wordList,
 * return the number of words in the shortest transformation sequence from beginWord to
 * endWord, or 0 if no such sequence exists.
 *
 * Constraints:
 * - 1 <= beginWord.length <= 10
 * - endWord.length == beginWord.length
 * - 0 <= wordList.length <= 5000
 * - All words consist of lowercase English letters and beginWord != endWord.
 *
 * Examples:
 * Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
 * Output: 5
 * Explanation: Changing one letter per step using wordList gives "hit" -> "hot" -> "dot" ->
 * "dog" -> "cog" (or via "lot" -> "log"), so the shortest sequence has 5 words.
 *
 * Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
 * Output: 0
 * Explanation: Every word after beginWord (including endWord) must be in wordList; since "cog"
 * is not in wordList, no valid transformation sequence exists.
 *
 * Technique: Breadth First Search (Traversal.md - "Breadth First Search" / "Applications: shortest path in graphs with unweighted edges").
 */
public class P04_WordLadder {

    /**
     * Returns the number of words in the shortest transformation sequence from beginWord to endWord.
     *
     * @param beginWord starting word
     * @param endWord target word
     * @param wordList dictionary of allowed intermediate/target words
     * @return shortest sequence length, or 0 if unreachable
     */
    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // TODO: Implement using BFS over single-letter word transformations.
        return 0;
    }

    public static void main(String[] args) {
        runTest("Classic hit -> cog",
                "hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog"), 5);

        runTest("Target missing from wordList",
                "hit", "cog", List.of("hot", "dot", "dog", "lot", "log"), 0);

        runTest("Single-step transformation",
                "a", "c", List.of("a", "b", "c"), 2);

        runTest("Unreachable word",
                "hot", "dog", List.of("hot", "dog"), 0);

        runTest("Empty wordList",
                "hit", "cog", List.of(), 0);
    }

    private static void runTest(String name, String beginWord, String endWord, List<String> wordList, int expected) {
        int actual = ladderLength(beginWord, endWord, wordList);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%d, actual=%d%n", status, name, expected, actual);
    }
}
