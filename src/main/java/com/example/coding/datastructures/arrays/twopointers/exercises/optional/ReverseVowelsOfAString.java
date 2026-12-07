package com.example.coding.datastructures.arrays.twopointers.exercises.optional;

/**
 * Reverse Vowels of a String.
 *
 * <p>Given a string {@code s}, reverse only all the vowels in the string and return it.
 * The vowels are {@code 'a'}, {@code 'e'}, {@code 'i'}, {@code 'o'}, and {@code 'u'},
 * and they can appear in both lower and upper cases.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length() <= 3 * 10^5}</li>
 *   <li>{@code s} consists of printable ASCII characters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:       s = "IceCreAm"
 * Output:      "AceCreIm"
 * Explanation: The vowels are 'I' (idx 0), 'e' (idx 2), 'e' (idx 5), and 'A' (idx 6).
 *              Swapping outer pair ('I', 'A') and inner pair ('e', 'e') yields "AceCreIm".
 *
 * Input:       s = "leetcode"
 * Output:      "leotcede"
 * Explanation: The vowels are 'e' (idx 1), 'e' (idx 2), 'o' (idx 5), and 'e' (idx 7).
 *              Swapping ('e' at 1, 'e' at 7) and ('e' at 2, 'o' at 5) yields "leotcede".
 * </pre>
 *
 * <p>Technique practised: Running from both ends of an array — Reverse an Array or String
 * (see {@code TwoPointers.md}).
 */
public class ReverseVowelsOfAString {

    /**
     * Reverses only the vowels in the input string {@code s}.
     *
     * @param s the input string
     * @return a new string with only its vowels reversed
     */
    public static String reverseVowels(String s) {
        // TODO: Implement using two pointers starting from both ends of the character array.
        return "";
    }

    private static void runTest(String name, String input, String expected) {
        String actual = reverseVowels(input);
        boolean passed = expected.equals(actual);
        System.out.printf("[%s] %s | expected=\"%s\", actual=\"%s\"%n",
                passed ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Mixed case vowels", "IceCreAm", "AceCreIm");
        runTest("Lowercase word", "leetcode", "leotcede");
        runTest("Empty string", "", "");
        runTest("Single vowel", "a", "a");
        runTest("No vowels", "bcdfg", "bcdfg");
        runTest("All vowels mixed case", "aeiouAEIOU", "UOIEAuoiea");
    }
}
