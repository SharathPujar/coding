package com.example.coding.datastructures.hashtable.exercises.must;

import java.util.Arrays;

/**
 * Top K Frequent Elements.
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, return the {@code k} most
 * frequent elements. You may return the answer in any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= nums.length &lt;= 10^5</li>
 *   <li>0 &lt;= k &lt;= number of unique elements in {@code nums}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 1, 1, 2, 2, 3], k = 2
 * Output: [1, 2]
 * Explanation: Frequencies are 1 -> 3, 2 -> 2, and 3 -> 1; the 2 most frequent elements
 * are 1 and 2.
 *
 * Input: nums = [1], k = 1
 * Output: [1]
 * Explanation: Only element 1 is present (frequency 1), so the top 1 element is [1].
 * </pre>
 *
 * <p>Technique: 8. Map + Heap Pattern (HashTable.md).
 */
public class TopKFrequentElements {

    public static int[] topKFrequent(int[] nums, int k) {
        // TODO: Build a frequency map and use a size-k min-heap (PriorityQueue) to rank elements.
        return new int[0];
    }

    public static void main(String[] args) {
        check("top 2", topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2), new int[] {1, 2});
        check("single element", topKFrequent(new int[] {1}, 1), new int[] {1});
        check(
                "negative values",
                topKFrequent(new int[] {4, 1, -1, 2, -1, 2, 3}, 2),
                new int[] {-1, 2});
        check("empty array", topKFrequent(new int[0], 0), new int[0]);
    }

    private static void check(String name, int[] actual, int[] expected) {
        int[] normActual = (actual == null) ? null : Arrays.copyOf(actual, actual.length);
        int[] normExpected = Arrays.copyOf(expected, expected.length);
        if (normActual != null) {
            Arrays.sort(normActual);
        }
        Arrays.sort(normExpected);
        boolean pass = Arrays.equals(normActual, normExpected);
        String status = pass ? "PASS" : "FAIL";
        System.out.println(
                status
                        + " ["
                        + name
                        + "] expected="
                        + Arrays.toString(expected)
                        + " actual="
                        + Arrays.toString(actual));
    }
}
