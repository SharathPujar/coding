package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * First Unique Character in a String.
 *
 * <p>Given a string {@code s}, find the first non-repeating character in it and return its index.
 * If it does not exist, return {@code -1}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= s.length &lt;= 10^5</li>
 *   <li>{@code s} consists of only lowercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "leetcode"
 * Output: 0
 * Explanation: Character counts are l:1, e:3, t:1, c:1, o:1, d:1; 'l' at index 0 is the
 * first character with frequency 1.
 *
 * Input: s = "loveleetcode"
 * Output: 2
 * Explanation: 'l' (indices 0, 4) and 'o' (indices 1, 9) repeat, so 'v' at index 2 is the
 * first non-repeating character.
 *
 * Input: s = "aabb"
 * Output: -1
 * Explanation: Both 'a' and 'b' appear twice, so no character has frequency 1.
 * </pre>
 *
 * <p>Technique: 1. Frequency Counting (HashTable.md).
 */
public class FirstUniqueCharacter {

    public static int firstUniqChar(String s) {
        // TODO: Count character frequencies first, then return the first index with count 1.
        return -1;
    }

    public static void main(String[] args) {
        check("first char unique", firstUniqChar("leetcode"), 0);
        check("middle char unique", firstUniqChar("loveleetcode"), 2);
        check("all repeating", firstUniqChar("aabb"), -1);
        check("empty string", firstUniqChar(""), -1);
        check("single char", firstUniqChar("z"), 0);
    }

    private static void check(String name, int actual, int expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
