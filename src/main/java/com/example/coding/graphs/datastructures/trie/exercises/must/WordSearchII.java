package com.example.coding.graphs.datastructures.trie.exercises.must;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Word Search II.
 *
 * <p>Given an {@code m x n} {@code board} of characters and a list of strings {@code words},
 * return all words on the board (in any order). Each word must be constructed from letters
 * of sequentially adjacent cells (horizontally or vertically neighboring). The same letter
 * cell may not be used more than once in a word.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= m, n <= 12}</li>
 *   <li>{@code 0 <= words.length <= 3 * 10^4}</li>
 *   <li>All characters and words are lowercase English letters; {@code words} are unique.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * board = [['o','a','a','n'],
 *          ['e','t','a','e'],
 *          ['i','h','k','r'],
 *          ['i','f','l','v']]
 * words = ["oath", "pea", "eat", "rain"]
 * Output: ["eat", "oath"]
 * Explanation: "oath" traces (0,0)'o'->(0,1)'a'->(1,1)'t'->(2,1)'h' and "eat" traces
 *   (1,3)'e'->(1,2)'a'->(1,1)'t'; "pea" (no 'p') and "rain" ('r' has no adjacent 'a') are absent.
 *
 * board = [['a','b'],
 *          ['c','d']]
 * words = ["abcb"]
 * Output: []
 * Explanation: Starting at (0,0)'a'->(0,1)'b', cell (0,1)'b' has no adjacent 'c' (only 'a' and 'd'),
 *   and cells cannot be reused, so "abcb" cannot be formed.
 * </pre>
 *
 * <p>Technique: Trie-Guided DFS Backtracking on 2D Grid (Trie.md - Usages: Word Search in Grids).
 */
public class WordSearchII {

    public static List<String> findWords(char[][] board, String[] words) {
        // TODO: Build a Trie from words and run DFS from each board cell guided by Trie nodes.
        return null;
    }

    private static List<String> sortedCopy(List<String> list) {
        if (list == null) {
            return null;
        }
        List<String> copy = new ArrayList<>(list);
        Collections.sort(copy);
        return copy;
    }

    private static void check(String name, List<String> expected, List<String> actual) {
        List<String> expSorted = sortedCopy(expected);
        List<String> actSorted = sortedCopy(actual);
        boolean pass = Objects.equals(expSorted, actSorted);
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expSorted + ", actual=" + actSorted);
    }

    public static void main(String[] args) {
        check("4x4 grid",
                List.of("eat", "oath"),
                findWords(
                        new char[][]{
                                {'o', 'a', 'a', 'n'},
                                {'e', 't', 'a', 'e'},
                                {'i', 'h', 'k', 'r'},
                                {'i', 'f', 'l', 'v'}
                        },
                        new String[]{"oath", "pea", "eat", "rain"}));

        check("cannot reuse same cell",
                List.of(),
                findWords(
                        new char[][]{{'a', 'b'}, {'c', 'd'}},
                        new String[]{"abcb"}));

        check("single cell board",
                List.of("a"),
                findWords(
                        new char[][]{{'a'}},
                        new String[]{"a", "aa"}));

        check("shared prefix words",
                List.of("ab", "abd", "abdc", "ac", "acd"),
                findWords(
                        new char[][]{{'a', 'b'}, {'c', 'd'}},
                        new String[]{"ab", "abd", "ac", "acd", "abdc"}));
    }
}
