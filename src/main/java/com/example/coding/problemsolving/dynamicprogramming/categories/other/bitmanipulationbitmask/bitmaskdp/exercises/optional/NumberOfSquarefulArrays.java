package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.bitmaskdp.exercises.optional;

/**
 * Number of Squareful Arrays
 *
 * <p>An array is <em>squareful</em> if the sum of every pair of adjacent elements is a perfect
 * square. Given an integer array {@code nums}, return the number of distinct permutations of
 * {@code nums} that are squareful. Two permutations {@code perm1} and {@code perm2} are different
 * if there is some index {@code i} such that {@code perm1[i] != perm2[i]}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 12}</li>
 *   <li>{@code 0 <= nums[i] <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 17, 8]
 * Output: 2
 * Explanation: Pair sums are 1 + 8 = 9 (3^2), 8 + 17 = 25 (5^2), and 1 + 17 = 18
 *   (not a square), so 8 must be in the middle: [1, 8, 17] and [17, 8, 1].
 *
 * Input: nums = [2, 2, 2]
 * Output: 1
 * Explanation: Only 1 distinct permutation exists, [2, 2, 2], and both adjacent
 *   pairs sum to 2 + 2 = 4 (2^2), so it is squareful.
 * </pre>
 *
 * <p>Technique: Pattern B — Subsets plus last element (BitmaskDP.md — Section 4:
 * {@code dp[mask][last]} = number of valid squareful paths over index subset {@code mask} ending at
 * index {@code last}, deduplicating identical values).
 */
public class NumberOfSquarefulArrays {

    /**
     * Counts the number of distinct squareful permutations of {@code nums}.
     *
     * @param nums input integer array
     * @return number of distinct squareful permutations
     */
    public static int numSquarefulPerms(int[] nums) {
        // TODO: implement using Pattern B bitmask DP (dp[mask][last])
        return 0;
    }

    public static void main(String[] args) {
        check("example 1 [1,17,8]", 2, numSquarefulPerms(new int[] {1, 17, 8}));
        check("all equal [2,2,2]", 1, numSquarefulPerms(new int[] {2, 2, 2}));
        check("impossible [1,1]", 0, numSquarefulPerms(new int[] {1, 1}));
        check("all zeros [0,0,0]", 1, numSquarefulPerms(new int[] {0, 0, 0}));
        check("single element [5]", 1, numSquarefulPerms(new int[] {5}));
        check("mixed duplicates [2,2,7,9]", 2, numSquarefulPerms(new int[] {2, 2, 7, 9}));
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + " actual=" + actual);
    }
}
