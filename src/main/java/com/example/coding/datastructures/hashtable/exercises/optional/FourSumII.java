package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * 4Sum II.
 *
 * <p>Given four integer arrays {@code nums1}, {@code nums2}, {@code nums3}, and {@code nums4} all
 * of length {@code n}, return the number of tuples {@code (i, j, k, l)} such that:
 * {@code 0 <= i, j, k, l < n} and {@code nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>n == nums1.length == nums2.length == nums3.length == nums4.length</li>
 *   <li>1 &lt;= n &lt;= 200</li>
 *   <li>-2^28 &lt;= nums1[i], nums2[i], nums3[i], nums4[i] &lt;= 2^28</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums1 = [1, 2], nums2 = [-2, -1], nums3 = [-1, 2], nums4 = [0, 2]
 * Output: 2
 * Explanation: Two index tuples (i, j, k, l) sum to 0:
 * (0, 0, 0, 1) -> 1 + (-2) + (-1) + 2 = 0, and (1, 1, 0, 0) -> 2 + (-1) + (-1) + 0 = 0.
 *
 * Input: nums1 = [0], nums2 = [0], nums3 = [0], nums4 = [0]
 * Output: 1
 * Explanation: Only the tuple (0, 0, 0, 0) exists, and 0 + 0 + 0 + 0 = 0.
 * </pre>
 *
 * <p>Technique: 2. Two-Sum / Complement Lookup (HashTable.md).
 */
public class FourSumII {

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
