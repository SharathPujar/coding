package com.example.coding.problemsolving.dynamicprogramming.categories.other.bitmanipulationbitmask.exercises.optional;

import java.util.Arrays;

/**
 * Minimum XOR Sum of Two Arrays
 *
 * <p>You are given two integer arrays {@code nums1} and {@code nums2} of length {@code n}. The XOR
 * sum of the two integer arrays is {@code (nums1[0] ^ nums2[0]) + (nums1[1] ^ nums2[1]) + ... +
 * (nums1[n - 1] ^ nums2[n - 1])}. Rearrange the elements of {@code nums2} such that the resulting
 * XOR sum is minimized, and return that minimum XOR sum.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n <= 14}</li>
 *   <li>{@code 0 <= nums1[i], nums2[i] <= 10^7}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums1 = [1, 2], nums2 = [2, 3]
 * Output: 2
 * Explanation: Rearranging nums2 to [3, 2] gives (1 ^ 3) + (2 ^ 2) = 2 + 0 = 2,
 *              which beats keeping [2, 3] ((1 ^ 2) + (2 ^ 3) = 3 + 1 = 4).
 *
 * Input: nums1 = [1, 0, 3], nums2 = [5, 3, 4]
 * Output: 8
 * Explanation: Rearranging nums2 to [5, 4, 3] pairs 1 with 5, 0 with 4, and 3 with 3,
 *              yielding the minimum XOR sum (1 ^ 5) + (0 ^ 4) + (3 ^ 3) = 4 + 4 + 0 = 8.
 * </pre>
 *
 * <p>Technique practised: Assignment / Permutation Bitmask DP using {@code Integer.bitCount(mask)}
 * (see {@code BitManipulationBitmask.md} - "Minimum XOR Sum of Two Arrays - Bitmask DP").
 */
public class MinimumXorSumOfTwoArrays {

    public static int minimumXORSum(int[] nums1, int[] nums2) {
        // TODO: Implement dp[mask] using i = Integer.bitCount(mask) to pair nums1[i] with unused nums2[j].
        return 0;
    }

    private static void runTest(String name, int[] nums1, int[] nums2, int expected) {
        int actual = minimumXORSum(nums1, nums2);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s | %s | nums1=%s, nums2=%s | expected=%d | actual=%d%n",
                status, name, Arrays.toString(nums1), Arrays.toString(nums2), expected, actual);
    }

    public static void main(String[] args) {
        runTest("Notes example", new int[]{1, 2}, new int[]{2, 3}, 2);
        runTest("3 elements", new int[]{1, 0, 3}, new int[]{5, 3, 4}, 8);
        runTest("Single element", new int[]{7}, new int[]{7}, 0);
        runTest("Zeros in nums1", new int[]{0, 0}, new int[]{1, 2}, 3);
    }
}
