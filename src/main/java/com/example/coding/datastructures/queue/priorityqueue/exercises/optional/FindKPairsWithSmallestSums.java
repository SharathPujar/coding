package com.example.coding.datastructures.queue.priorityqueue.exercises.optional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Find K Pairs with Smallest Sums.
 *
 * <p>You are given two integer arrays {@code nums1} and {@code nums2} sorted in non-decreasing
 * order and an integer {@code k}. Define a pair {@code (u, v)} which consists of one element from
 * {@code nums1} and one element from {@code nums2}. Return the {@code k} pairs
 * {@code (u1, v1), (u2, v2), ..., (uk, vk)} with the smallest sums.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= nums1.length, nums2.length &lt;= 10^5</li>
 *   <li>-10^9 &lt;= nums1[i], nums2[i] &lt;= 10^9</li>
 *   <li>0 &lt;= k &lt;= 10^4</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums1 = [1, 7, 11], nums2 = [2, 4, 6], k = 3
 * Output: [[1, 2], [1, 4], [1, 6]]
 * Explanation: Pair sums starting from the smallest are 1+2=3, 1+4=5, 1+6=7, while the next
 * smallest is 7+2=9, so the first 3 pairs are [1, 2], [1, 4], [1, 6].
 *
 * Input: nums1 = [1, 1, 2], nums2 = [1, 2, 3], k = 2
 * Output: [[1, 1], [1, 1]]
 * Explanation: Both nums1[0]=1 and nums1[1]=1 pair with nums2[0]=1 for the minimum sum
 * 1+1=2 (next smallest sums are 3), yielding [[1, 1], [1, 1]].
 * </pre>
 *
 * <p>Technique: Merge K sorted (PriorityQueue.md &rarr; Patterns &rarr; Merge K sorted) using a
 * min-heap to merge {@code min(k, nums1.length)} sorted pair streams.
 */
public class FindKPairsWithSmallestSums {

    public static List<int[]> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        // TODO: Seed a min-heap with (i, 0) for i < min(k, nums1.length) and advance j on poll.
        return new ArrayList<>();
    }

    private static String formatPairs(List<int[]> pairs) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < pairs.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(Arrays.toString(pairs.get(i)));
        }
        sb.append("]");
        return sb.toString();
    }

    private static boolean pairsEqual(List<int[]> a, List<int[]> b) {
        if (a.size() != b.size()) {
            return false;
        }
        for (int i = 0; i < a.size(); i++) {
            if (!Arrays.equals(a.get(i), b.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static void verify(
            String name, int[] nums1, int[] nums2, int k, List<int[]> expected) {
        List<int[]> actual = kSmallestPairs(
                Arrays.copyOf(nums1, nums1.length),
                Arrays.copyOf(nums2, nums2.length),
                k);
        String status = pairsEqual(actual, expected) ? "PASS" : "FAIL";
        System.out.printf(
                "[%s] %s | expected=%s, actual=%s%n",
                status, name, formatPairs(expected), formatPairs(actual));
    }

    public static void main(String[] args) {
        verify(
                "standard example",
                new int[]{1, 7, 11},
                new int[]{2, 4, 6},
                3,
                Arrays.asList(new int[]{1, 2}, new int[]{1, 4}, new int[]{1, 6}));
        verify(
                "duplicate values",
                new int[]{1, 1, 2},
                new int[]{1, 2, 3},
                2,
                Arrays.asList(new int[]{1, 1}, new int[]{1, 1}));
        verify(
                "k exceeds total pairs",
                new int[]{1, 2},
                new int[]{3},
                3,
                Arrays.asList(new int[]{1, 3}, new int[]{2, 3}));
        verify(
                "empty input array",
                new int[]{},
                new int[]{1, 2},
                3,
                Arrays.asList());
        verify(
                "negative numbers",
                new int[]{-5, 0},
                new int[]{-3, 4},
                2,
                Arrays.asList(new int[]{-5, -3}, new int[]{0, -3}));
    }
}
