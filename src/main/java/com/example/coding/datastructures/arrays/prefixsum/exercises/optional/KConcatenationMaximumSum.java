package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * K-Concatenation Maximum Sum (LeetCode 1191).
 *
 * <p>Given an integer array {@code arr} and an integer {@code k}, modify the
 * array by repeating it {@code k} times. Return the maximum sub-array sum in
 * the modified array. Note that the length of the sub-array can be {@code 0}
 * and its sum in that case is {@code 0}. Since the answer can be very large,
 * return it modulo {@code 10^9 + 7}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= arr.length <= 10^5}</li>
 *   <li>{@code 1 <= k <= 10^5}</li>
 *   <li>{@code -10^4 <= arr[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: arr = [1, 2], k = 3
 * Output: 9
 * Explanation: Concatenating gives [1, 2, 1, 2, 1, 2]; since all elements are positive, the entire array sums to 3 * (1 + 2) = 9.
 *
 * Input: arr = [1, -2, 1], k = 5
 * Output: 2
 * Explanation: Total array sum is 0, so the best subarray [1, 1] spans the end of one copy and start of the next for sum 1 + 1 = 2.
 * </pre>
 *
 * <p>Technique: Kadane's Algorithm + Prefix/Suffix Sums across k copies
 * ({@code PrefixSum.md} section: "Applied > K-Concatenation Sum - Not needed for Interviews").
 */
public class KConcatenationMaximumSum {

    /**
     * Computes the maximum subarray sum (possibly empty) in {@code arr} repeated {@code k} times, mod 10^9 + 7.
     *
     * @param arr the base integer array
     * @param k   number of concatenations
     * @return maximum subarray sum modulo 1_000_000_007
     */
    public static int kConcatenationMaxSum(int[] arr, int k) {
        // TODO: Handle k == 1, k >= 2 (two-copy Kadane), and totalSum > 0 with (k - 2) * totalSum using long mod 1_000_000_007.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("all positive k=3", 9, kConcatenationMaxSum(new int[]{1, 2}, 3));
        check("boundary wrap k=5", 2, kConcatenationMaxSum(new int[]{1, -2, 1}, 5));
        check("all negative returns 0", 0, kConcatenationMaxSum(new int[]{-1, -2}, 7));
        check("single copy k=1", 1, kConcatenationMaxSum(new int[]{1, -1, 1}, 1));
        check("modulo 10^9+7 overflow check", 999_999_993, kConcatenationMaxSum(new int[]{10_000, 10_000}, 100_000));
    }
}
