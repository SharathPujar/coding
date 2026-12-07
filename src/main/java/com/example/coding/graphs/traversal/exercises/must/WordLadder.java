package com.example.coding.graphs.traversal.exercises.must;

import java.util.List;

/**
 * Word Ladder
 *
 * <p>A transformation sequence from word {@code beginWord} to word {@code endWord} using a
 * dictionary {@code wordList} is a sequence of words
 * {@code beginWord -> s1 -> s2 -> ... -> sk} such that:
 * <ul>
 *   <li>Every adjacent pair of words differs by a single letter.</li>
 *   <li>Every {@code si} for {@code 1 <= i <= k} is in {@code wordList}. Note that
 *       {@code beginWord} does not need to be in {@code wordList}.</li>
 *   <li>{@code sk == endWord}.</li>
 * </ul>
 *
 * <p>Given two words, {@code beginWord} and {@code endWord}, and a dictionary {@code wordList},
 * return the number of words in the shortest transformation sequence from {@code beginWord} to
 * {@code endWord}, or {@code 0} if no such sequence exists.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= beginWord.length <= 10}</li>
 *   <li>{@code endWord.length == beginWord.length}</li>
 *   <li>{@code 0 <= wordList.length <= 5000}</li>
 *   <li>All words consist of lowercase English letters and {@code beginWord != endWord}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
 * Output: 5
 * Explanation: Changing one letter per step using wordList gives "hit" -> "hot" -> "dot" ->
 * "dog" -> "cog" (or via "lot" -> "log"), so the shortest sequence has 5 words.
 *
 * Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
 * Output: 0
 * Explanation: Every word after beginWord (including endWord) must be in wordList; since "cog"
 * is not in wordList, no valid transformation sequence exists.
 * </pre>
 *
 * <p>Technique: Breadth First Search (Traversal.md - "Breadth First Search" / "Applications: shortest path in graphs with unweighted edges").
 */
public class WordLadder {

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
