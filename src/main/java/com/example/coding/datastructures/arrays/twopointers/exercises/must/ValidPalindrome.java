package com.example.coding.datastructures.arrays.twopointers.exercises.must;

/**
 * Valid Palindrome.
 *
 * <p>A phrase is a palindrome if, after converting all uppercase letters into lowercase
 * letters and removing all non-alphanumeric characters, it reads the same forward and
 * backward. Alphanumeric characters include letters and numbers.
 * Given a string {@code s}, return {@code true} if it is a palindrome, or {@code false} otherwise.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= s.length() <= 2 * 10^5}</li>
 *   <li>{@code s} consists only of printable ASCII characters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:       s = "A man, a plan, a canal: Panama"
 * Output:      true
 * Explanation: Keeping only alphanumeric characters and lowercasing produces
 *              "amanaplanacanalpanama", which reads the same forward and backward.
 *
 * Input:       s = "race a car"
 * Output:      false
 * Explanation: After stripping spaces and lowercasing to "raceacar", two pointers match
 *              'r', 'a', 'c' from both ends, then 'e' (idx 3) != 'a' (idx 4).
 * </pre>
 *
 * <p>Technique practised: Running from both ends of an array — Checking if a String is a Palindrome
 * (see {@code TwoPointers.md}).
 */
public class ValidPalindrome {

    /**
     * Checks whether {@code s} is a palindrome considering only alphanumeric characters and ignoring case.
     *
     * @param s the input string
     * @return {@code true} if {@code s} is a valid palindrome, {@code false} otherwise
     */
    public static boolean isPalindrome(String s) {
        // TODO: Implement using two pointers moving inward while skipping non-alphanumeric characters.
        return false;
    }

    private static void runTest(String name, String input, boolean expected) {
        boolean actual = isPalindrome(input);
        boolean passed = (expected == actual);
        System.out.printf("[%s] %s | expected=%s, actual=%s%n",
                passed ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        runTest("Classic palindrome phrase", "A man, a plan, a canal: Panama", true);
        runTest("Non-palindrome phrase", "race a car", false);
        runTest("Whitespace only", " ", true);
        runTest("Empty string", "", true);
        runTest("Digit and letter mismatch", "0P", false);
        runTest("Punctuation inside palindrome", "ab_a", true);
    }
}
