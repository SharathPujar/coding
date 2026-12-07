package com.example.coding.datastructures.queue.priorityqueue.exercises.optional;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Top K Frequent Elements.
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, return the {@code k} most
 * frequent elements. You may return the answer in any order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= nums.length &lt;= 10^5</li>
 *   <li>1 &lt;= k &lt;= number of unique elements in {@code nums}</li>
 *   <li>The answer is guaranteed to be unique for the given {@code k}.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 1, 1, 2, 2, 3], k = 2
 * Output: [1, 2]
 * Explanation: Element frequencies are 1: 3, 2: 2, and 3: 1; the 2 most frequent elements are
 * 1 and 2.
 *
 * Input: nums = [1], k = 1
 * Output: [1]
 * Explanation: The only element is 1 (frequency 1), so the top 1 element is [1].
 * </pre>
 *
 * <p>Technique: Top K (PriorityQueue.md &rarr; Patterns &rarr; Top K) using a frequency map and a
 * min-heap keyed by frequency.
 */
public class TopKFrequentElements {

    public static int[] topKFrequent(int[] nums, int k) {
        // TODO: Count frequencies with a HashMap and keep the top k entries in a min-heap of size k.
        return new int[0];
    }

    private static void verify(String name, int[] nums, int k, int[] expected) {
        int[] actual = topKFrequent(Arrays.copyOf(nums, nums.length), k);
        int[] sortedActual = Arrays.copyOf(actual, actual.length);
        int[] sortedExpected = Arrays.copyOf(expected, expected.length);
        Arrays.sort(sortedActual);
        Arrays.sort(sortedExpected);
        String status = Arrays.equals(sortedActual, sortedExpected) ? "PASS" : "FAIL";
        System.out.printf(
                "[%s] %s | expected=%s, actual=%s%n",
                status, name, Arrays.toString(expected), Arrays.toString(actual));
    }

    public static void main(String[] args) {
        verify("standard example", new int[]{1, 1, 1, 2, 2, 3}, 2, new int[]{1, 2});
        verify("single element", new int[]{1}, 1, new int[]{1});
        verify("negatives and ties outside top k", new int[]{4, 1, -1, 2, -1, 2, 3}, 2, new int[]{-1, 2});
        verify("k equals unique count", new int[]{5, 5, 5, 6, 6, 7}, 3, new int[]{5, 6, 7});
        verify("top 1 negative", new int[]{-3, -3, -2, -2, -2, -1}, 1, new int[]{-2});
    }
}
