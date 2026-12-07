package com.example.coding.datastructures.stacks.monotonicstack.exercises.optional;

import java.util.Objects;

/**
 * Remove K Digits
 *
 * <p>Given a string {@code num} representing a non-negative integer, and an integer {@code k},
 * return the smallest possible integer after removing {@code k} digits from {@code num}.
 * The result must not contain leading zeros (except for {@code "0"} itself).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= k <= num.length <= 10^5} (or {@code k == 0})</li>
 *   <li>{@code num} consists of only digits and has no leading zeros except possibly {@code "0"}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: num = "1432219", k = 3
 * Output: "1219"
 * Explanation: Scan left to right popping larger preceding digits while k > 0:
 *              '3' pops '4' (k=2), '2' pops '3' (k=1), and '1' pops one '2' (k=0), leaving "1219".
 *
 * Input: num = "10200", k = 1
 * Output: "200"
 * Explanation: '0' at index 1 pops the larger leading '1' (using k = 1), leaving "0200";
 *              stripping the leading zero produces "200".
 * </pre>
 *
 * <p>Technique: Monotonic Increasing Stack + Greedy — greedily pop larger preceding digits
 * whenever a smaller digit is encountered while removal budget {@code k} remains
 * (see MonotonicStack.md section: "Patterns > with Greedy").
 */
public class RemoveKDigits {

    /**
     * Returns the smallest integer string obtainable by removing k digits from num.
     *
     * @param num non-negative integer string
     * @param k   number of digits to remove
     * @return smallest resulting integer string without leading zeros
     */
    public static String removeKdigits(String num, int k) {
        // TODO: Implement using a monotonic increasing stack and greedy digit removal.
        return "";
    }

    private static void check(String name, String actual, String expected) {
        boolean pass = Objects.equals(actual, expected);
        System.out.printf("%s: %s (expected=\"%s\", actual=\"%s\")%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        check("standard example", removeKdigits("1432219", 3), "1219");
        check("leading zeros stripped", removeKdigits("10200", 1), "200");
        check("remove all digits", removeKdigits("10", 2), "0");
        check("single zero remaining", removeKdigits("10", 1), "0");
        check("increasing digits remove from end", removeKdigits("12345", 2), "123");
        check("all zeros after leading removal", removeKdigits("10001", 1), "1");
        check("duplicate digits", removeKdigits("112", 1), "11");
        check("zero removals", removeKdigits("123", 0), "123");
    }
}
