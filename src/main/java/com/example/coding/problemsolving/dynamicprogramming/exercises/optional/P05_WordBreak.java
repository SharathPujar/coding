package com.example.coding.problemsolving.dynamicprogramming.exercises.optional;

import java.util.List;

/**
 * Word Break
 *
 * Given a string s and a dictionary of strings wordDict, return true if
 * s can be segmented into a space-separated sequence of one or more dictionary words. Note
 * that the same word in the dictionary may be reused multiple times in the segmentation.
 *
 * Constraints:
 * - 1 <= s.length <= 300
 * - 1 <= wordDict.length <= 1000
 * - 1 <= wordDict[i].length <= 20
 *
 * Examples:
 * Input: s = "leetcode", wordDict = ["leet", "code"]
 * Output: true
 * Explanation: Starting with dp[0] = true, "leet" (indices 0..3) sets dp[4] = true, and
 * "code" (indices 4..7) extends dp[4] to set dp[8] = true ("leet code").
 *
 * Input: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
 * Output: false
 * Explanation: Reachable splits "cat" + "sand" (dp[3] -> dp[7]) and "cats" + "and"
 * (dp[4] -> dp[7]) both leave the suffix "og", which is not in wordDict (dp[9] = false).
 *
 * Technique: Possibility problems (determining if a task is achievable) — see
 * DynamicProgramming.md section "Categories -> Possibility problems".
 */
public class P05_WordBreak {

    public static boolean wordBreak(String s, List<String> wordDict) {
        // TODO: Implement word break reachability using dynamic programming
        return false;
    }

    public static void main(String[] args) {
        check("leetcode", List.of("leet", "code"), true);
        check("applepenapple", List.of("apple", "pen"), true);
        check("catsandog", List.of("cats", "dog", "sand", "and", "cat"), false);
        check("a", List.of("a"), true);
        check("a", List.of("b"), false);
        check("aaaaaaa", List.of("aaaa", "aaa"), true);
    }

    private static void check(String s, List<String> wordDict, boolean expected) {
        boolean actual = wordBreak(s, wordDict);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | s=\"%s\", wordDict=%s | expected=%b, actual=%b%n",
                status, s, wordDict, expected, actual);
    }
}
