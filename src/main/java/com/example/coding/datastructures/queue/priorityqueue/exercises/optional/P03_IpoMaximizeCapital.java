package com.example.coding.datastructures.queue.priorityqueue.exercises.optional;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * IPO (Maximize Capital).
 *
 * You are given n projects where the i-th project has a pure profit
 * profits[i] and a minimum capital of capital[i] needed to start it. Initially, you
 * have w capital. When you finish a project, you obtain its pure profit and add it to your
 * total capital. Pick a list of at most k distinct projects to maximize your final capital,
 * and return that final maximized capital.
 *
 * Constraints:
 * - 0 <= k <= 10^5
 * - 0 <= w <= 10^9
 * - 1 <= profits.length == capital.length <= 10^5
 *
 * Examples:
 * Input: k = 2, w = 0, profits = [1, 2, 3], capital = [0, 1, 1]
 * Output: 4
 * Explanation: Start with w=0 and pick project 0 (capital 0, profit 1) to reach w=1; projects
 * 1 and 2 are then affordable, so pick project 2 (profit 3) for final capital 1+3=4.
 *
 * Input: k = 3, w = 0, profits = [1, 2, 3], capital = [0, 1, 2]
 * Output: 6
 * Explanation: With w=0, pick project 0 (profit 1) to reach w=1, then project 1 (profit 2) to
 * reach w=3, and finally project 2 (capital 2, profit 3) for 3+3=6.
 *
 * Technique: Two Heaps (PriorityQueue.md -> Patterns -> Two Heaps) using a min-heap by
 * required capital and a max-heap by profit for affordable projects.
 */
public class P03_IpoMaximizeCapital {

    public static int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        // TODO: Move affordable projects from minCapitalHeap to maxProfitHeap and greedily pick top profit up to k times.
        return 0;
    }

    private static void verify(
            String name, int k, int w, int[] profits, int[] capital, int expected) {
        int actual = findMaximizedCapital(
                k,
                w,
                Arrays.copyOf(profits, profits.length),
                Arrays.copyOf(capital, capital.length));
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        verify("standard example 1", 2, 0, new int[]{1, 2, 3}, new int[]{0, 1, 1}, 4);
        verify("standard example 2", 3, 0, new int[]{1, 2, 3}, new int[]{0, 1, 2}, 6);
        verify("no affordable projects", 1, 0, new int[]{1, 2, 3}, new int[]{1, 1, 2}, 0);
        verify("k larger than project count", 10, 5, new int[]{2, 4}, new int[]{0, 3}, 11);
        verify("zero projects allowed", 0, 5, new int[]{10}, new int[]{0}, 5);
    }
}
