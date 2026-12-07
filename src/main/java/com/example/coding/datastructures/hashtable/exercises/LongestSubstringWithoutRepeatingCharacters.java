package com.example.coding.datastructures.hashtable.exercises;

/**
 * Longest Substring Without Repeating Characters.
 *
 * <p>Given a string {@code s}, find the length of the longest substring without repeating
 * characters.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= s.length &lt;= 5 * 10^4</li>
 *   <li>{@code s} consists of English letters, digits, symbols, and spaces.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: s = "abcabcbb" -> Output: 3  ("abc")
 * Input: s = "pwwkew"   -> Output: 3  ("wke")
 * </pre>
 *
 * <p>Technique: 7. Sliding Window + HashMap (HashTable.md).
 */
public class LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String s) {
        // TODO: Maintain a sliding window with a HashMap tracking characters / last seen indices.
        return 0;
    }

    public static void main(String[] args) {
        check("repeating pattern", lengthOfLongestSubstring("abcabcbb"), 3);
        check("all identical", lengthOfLongestSubstring("bbbbb"), 1);
        check("middle longest", lengthOfLongestSubstring("pwwkew"), 3);
        check("empty string", lengthOfLongestSubstring(""), 0);
        check("left pointer never moves back", lengthOfLongestSubstring("abba"), 2);
    }

    private static void check(String name, int actual, int expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
