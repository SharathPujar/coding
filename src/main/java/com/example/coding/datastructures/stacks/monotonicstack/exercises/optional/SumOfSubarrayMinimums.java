package com.example.coding.datastructures.stacks.monotonicstack.exercises.optional;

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
 * Explanation: Subarray minimums are [3]->3, [1]->1, [2]->2, [4]->4, [3,1]->1, [1,2]->1,
 *              [2,4]->2, [3,1,2]->1, [1,2,4]->1, [3,1,2,4]->1; total = 17
 *              (contributions: 3*1 + 1*6 + 2*2 + 4*1 = 17).
 *
 * Input: arr = [11, 81, 94, 43, 3]
 * Output: 444
 * Explanation: Element contributions (value * left_span * right_span):
 *              11*(1*4)=44, 81*(1*2)=162, 94*(1*1)=94, 43*(3*1)=129, 3*(5*1)=15;
 *              summing 44 + 162 + 94 + 129 + 15 = 444.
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
