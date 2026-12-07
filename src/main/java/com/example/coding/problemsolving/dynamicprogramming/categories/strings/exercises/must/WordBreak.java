package com.example.coding.problemsolving.dynamicprogramming.categories.strings.exercises.must;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Word Break
 *
 * <p>Given a non-empty string {@code s} and a dictionary {@code wordDict} of non-empty words,
 * determine if {@code s} can be segmented into a space-separated sequence of one or more
 * dictionary words. The same word in the dictionary may be reused multiple times.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s.length() <= 300}</li>
 *   <li>{@code 0 <= wordDict.size() <= 1000}</li>
 *   <li>{@code s} and words in {@code wordDict} consist of lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input:  s = "leetcode", wordDict = ["leet", "code"]
 *   Output: true
 *   Explanation: s[0..4) = "leet" and s[4..8) = "code" are both in wordDict, so
 *     "leetcode" segments into "leet code".
 *
 *   Input:  s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
 *   Output: false
 *   Explanation: Valid prefixes reach index 7 via "cat"+"sand" or "cats"+"and", leaving
 *     "og" (not in wordDict), while "dog" at s[6..9) fails because index 6 is unreachable.
 * </pre>
 *
 * <p>Technique: Template 1 — Prefix DP with a split point (partitioning)
 * (see {@code Strings.md}, section "Template 1: Prefix DP with a split point (partitioning)").
 */
public class WordBreak {

    public static boolean wordBreak(String s, List<String> wordDict) {
        // TODO: implement using Prefix DP with a split point
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("basic segmented", true,
                wordBreak("leetcode", Arrays.asList("leet", "code")));
        check("reuse word", true,
                wordBreak("applepenapple", Arrays.asList("apple", "pen")));
        check("cannot segment", false,
                wordBreak("catsandog", Arrays.asList("cats", "dog", "sand", "and", "cat")));
        check("single char match", true,
                wordBreak("a", Collections.singletonList("a")));
        check("single char mismatch", false,
                wordBreak("a", Collections.singletonList("b")));
        check("empty dict", false,
                wordBreak("a", Collections.emptyList()));
        check("overlapping prefixes valid", true,
                wordBreak("aaaaaaa", Arrays.asList("aaaa", "aaa")));
        check("odd length even dict", false,
                wordBreak("aaaaaaa", Arrays.asList("aaaa", "aa")));
    }
}
