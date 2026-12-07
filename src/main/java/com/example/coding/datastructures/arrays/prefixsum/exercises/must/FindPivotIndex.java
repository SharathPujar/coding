package com.example.coding.datastructures.arrays.prefixsum.exercises.must;

/**
 * Find Pivot Index (LeetCode 724).
 *
 * <p>Given an array of integers {@code nums}, calculate the pivot (equilibrium)
 * index of this array. The pivot index is the index where the sum of all the
 * numbers strictly to the left of the index is equal to the sum of all the
 * numbers strictly to the index's right. Return the leftmost pivot index, or
 * {@code -1} if no such index exists.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= nums.length <= 10^4}</li>
 *   <li>{@code -1000 <= nums[i] <= 1000}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 7, 3, 6, 5, 6]
 * Output: 3
 * Explanation: At index 3 (value 6), left sum is 1 + 7 + 3 = 11 and right sum is 5 + 6 = 11; earlier indices do not balance.
 *
 * Input: nums = [1, 2, 3]
 * Output: -1
 * Explanation: Left/right sum pairs are (0, 5) at index 0, (1, 3) at index 1, and (3, 0) at index 2; none are equal.
 * </pre>
 *
 * <p>Technique: Equilibrium Index via total sum and running left prefix sum
 * ({@code PrefixSum.md} section: "Basic > Checking Equilibrium Index").
 */
public class FindPivotIndex {

    /**
     * Returns the leftmost equilibrium index where left sum equals right sum.
     *
     * @param nums the input integer array
     * @return leftmost pivot index, or -1 if none exists
     */
    public static int pivotIndex(int[] nums) {
        // TODO: Compute total sum and track running leftSum to find where leftSum == totalSum - leftSum - nums[i].
        return -1;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("standard pivot at index 3", 3, pivotIndex(new int[]{1, 7, 3, 6, 5, 6}));
        check("no pivot index", -1, pivotIndex(new int[]{1, 2, 3}));
        check("pivot at index 0", 0, pivotIndex(new int[]{2, 1, -1}));
        check("pivot at last index", 5, pivotIndex(new int[]{-1, -1, 0, 1, 1, 0}));
        check("single element", 0, pivotIndex(new int[]{42}));
    }
}
