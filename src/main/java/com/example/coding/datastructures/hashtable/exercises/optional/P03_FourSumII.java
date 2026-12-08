package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * 4Sum II.
 *
 * Given four integer arrays nums1, nums2, nums3, and nums4 all
 * of length n, return the number of tuples (i, j, k, l) such that:
 * 0 <= i, j, k, l < n and nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0.
 *
 * Constraints:
 * - n == nums1.length == nums2.length == nums3.length == nums4.length
 * - 1 <= n <= 200
 * - -2^28 <= nums1[i], nums2[i], nums3[i], nums4[i] <= 2^28
 *
 * Examples:
 * Input: nums1 = [1, 2], nums2 = [-2, -1], nums3 = [-1, 2], nums4 = [0, 2]
 * Output: 2
 * Explanation: Two index tuples (i, j, k, l) sum to 0:
 * (0, 0, 0, 1) -> 1 + (-2) + (-1) + 2 = 0, and (1, 1, 0, 0) -> 2 + (-1) + (-1) + 0 = 0.
 *
 * Input: nums1 = [0], nums2 = [0], nums3 = [0], nums4 = [0]
 * Output: 1
 * Explanation: Only the tuple (0, 0, 0, 0) exists, and 0 + 0 + 0 + 0 = 0.
 *
 * Technique: 2. Two-Sum / Complement Lookup (HashTable.md).
 */
public class P03_FourSumII {

    public static int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        // TODO: Store pair sum frequencies for nums1 + nums2, then look up -(c + d) for nums3 + nums4.
        return 0;
    }

    public static void main(String[] args) {
        check(
                "example one",
                fourSumCount(
                        new int[] {1, 2},
                        new int[] {-2, -1},
                        new int[] {-1, 2},
                        new int[] {0, 2}),
                2);
        check(
                "all zeros",
                fourSumCount(new int[] {0}, new int[] {0}, new int[] {0}, new int[] {0}),
                1);
        check(
                "no zero sum",
                fourSumCount(new int[] {1}, new int[] {1}, new int[] {1}, new int[] {1}),
                0);
        check(
                "multiple duplicates",
                fourSumCount(
                        new int[] {-1, -1},
                        new int[] {-1, 1},
                        new int[] {-1, 1},
                        new int[] {1, -1}),
                6);
    }

    private static void check(String name, int actual, int expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
