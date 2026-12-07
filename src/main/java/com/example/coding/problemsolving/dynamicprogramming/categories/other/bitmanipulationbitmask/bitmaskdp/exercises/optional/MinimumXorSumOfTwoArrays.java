package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.bitmaskdp.exercises.optional;

/**
 * Minimum XOR Sum of Two Arrays
 *
 * <p>You are given two integer arrays {@code nums1} and {@code nums2} of length {@code n}.
 * The XOR sum of the two integer arrays is {@code (nums1[0] XOR nums2[0]) + (nums1[1] XOR nums2[1]) + ... + (nums1[n - 1] XOR nums2[n - 1])}.
 *
 * <p>Rearrange the elements of {@code nums2} such that the resulting XOR sum is minimized, and
 * return that minimum XOR sum.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code n == nums1.length == nums2.length}</li>
 *   <li>{@code 1 <= n <= 14}</li>
 *   <li>{@code 0 <= nums1[i], nums2[i] <= 10^7}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums1 = [1, 2], nums2 = [2, 3]
 * Output: 2
 * Explanation: Rearranging nums2 to [3, 2] gives (1 XOR 3) + (2 XOR 2) = 2 + 0 = 2,
 *   which beats [2, 3] with (1 XOR 2) + (2 XOR 3) = 3 + 1 = 4.
 *
 * Input: nums1 = [1, 0, 3], nums2 = [5, 3, 4]
 * Output: 8
 * Explanation: Rearranging nums2 to [5, 4, 3] gives (1 XOR 5) + (0 XOR 4) + (3 XOR 3)
 *   = 4 + 4 + 0 = 8, which is minimal across all 6 permutations of nums2.
 * </pre>
 *
 * <p>Technique: Pattern A — DP over subsets / assignment problem (BitmaskDP.md — Section 3:
 * {@code dp[mask]} = minimum cost pairing the first {@code Integer.bitCount(mask)} elements of
 * {@code nums1} with the elements of {@code nums2} in {@code mask}).
 */
public class MinimumXorSumOfTwoArrays {

    /**
     * Returns the minimum possible XOR sum after rearranging {@code nums2}.
     *
     * @param nums1 first integer array
     * @param nums2 second integer array to rearrange
     * @return minimum XOR sum
     */
    public static int minimumXORSum(int[] nums1, int[] nums2) {
        // TODO: implement using Pattern A bitmask DP over subsets
        return 0;
    }

    public static void main(String[] args) {
        check("example 1", 2, minimumXORSum(new int[] {1, 2}, new int[] {2, 3}));
        check("example 2", 8, minimumXORSum(new int[] {1, 0, 3}, new int[] {5, 3, 4}));
        check("single element", 4, minimumXORSum(new int[] {7}, new int[] {3}));
        check("identical multiset", 0, minimumXORSum(new int[] {4, 1, 9}, new int[] {9, 4, 1}));
        check("all zeros in nums1", 7, minimumXORSum(new int[] {0, 0, 0}, new int[] {1, 2, 4}));
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + " actual=" + actual);
    }
}
