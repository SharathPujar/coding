package com.example.coding.datastructures.stacks.monotonicstack.exercises;

/**
 * Sum of Subarray Minimums
 *
 * <p>Given an array of integers {@code arr}, find the sum of {@code min(b)} where {@code b}
 * ranges over every contiguous subarray of {@code arr}. Since the answer may be large, return
 * the answer modulo {@code 10^9 + 7}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= arr.length <= 3 * 10^4}</li>
 *   <li>{@code 1 <= arr[i] <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: arr = [3, 1, 2, 4]
 * Output: 17
 *
 * Input: arr = [11, 81, 94, 43, 3]
 * Output: 444
 * </pre>
 *
 * <p>Technique: Monotonic Stack + Dynamic Programming / Contribution Counting — compute each
 * element's Previous Less Element (PLE) and Next Less Element (NLE) distances to count how many
 * subarrays have it as their minimum
 * (see MonotonicStack.md section: "Patterns > with Dynamic Programming").
 */
public class SumOfSubarrayMinimums {

    /**
     * Computes the sum of minimum elements over all contiguous subarrays, modulo 10^9 + 7.
     *
     * @param arr input array of integers
     * @return sum of subarray minimums modulo 1_000_000_007
     */
    public static int sumSubarrayMins(int[] arr) {
        // TODO: Implement using monotonic stacks for PLE/NLE or DP + monotonic stack.
        return 0;
    }

    private static void check(String name, int actual, int expected) {
        boolean pass = actual == expected;
        System.out.printf("%s: %s (expected=%d, actual=%d)%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }

    public static void main(String[] args) {
        check("example 1", sumSubarrayMins(new int[]{3, 1, 2, 4}), 17);
        check("example 2", sumSubarrayMins(new int[]{11, 81, 94, 43, 3}), 444);
        check("duplicate values", sumSubarrayMins(new int[]{2, 2, 2}), 12);
        check("single element", sumSubarrayMins(new int[]{5}), 5);
        check("large values modulo", sumSubarrayMins(new int[]{1_000_000_000, 1_000_000_000}), 999_999_986);
    }
}
