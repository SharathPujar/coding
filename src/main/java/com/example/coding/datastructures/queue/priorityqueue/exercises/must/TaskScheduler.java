package com.example.coding.datastructures.queue.priorityqueue.exercises.must;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Task Scheduler.
 *
 * <p>You are given an array of CPU tasks {@code tasks}, each represented by an uppercase English
 * letter, and a cooling interval {@code n}. Each interval allows executing one task or remaining
 * idle, and identical tasks must be separated by at least {@code n} intervals. Return the minimum
 * number of intervals required to finish all tasks.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= tasks.length &lt;= 10^4</li>
 *   <li>tasks[i] is an uppercase English letter ('A'-'Z')</li>
 *   <li>0 &lt;= n &lt;= 100</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: tasks = ['A', 'A', 'A', 'B', 'B', 'B'], n = 2
 * Output: 8
 * Explanation: A and B each appear 3 times with cooldown n=2; one optimal schedule is
 * A -> B -> idle -> A -> B -> idle -> A -> B, taking 8 intervals.
 *
 * Input: tasks = ['A', 'C', 'A', 'B', 'D', 'B'], n = 1
 * Output: 6
 * Explanation: With cooldown n=1 and enough distinct tasks, a schedule like
 * A -> B -> C -> A -> B -> D satisfies the gap without idle intervals, taking 6 intervals.
 * </pre>
 *
 * <p>Technique: Minimum Number (PriorityQueue.md &rarr; Patterns &rarr; Minimum Number) using a
 * max-heap of task frequencies and cooldown scheduling.
 */
public class TaskScheduler {

    public static int leastInterval(char[] tasks, int n) {
        // TODO: Use a max-heap of remaining task frequencies (with a cooldown queue or cycle simulation).
        return 0;
    }

    private static void verify(String name, char[] tasks, int n, int expected) {
        int actual = leastInterval(Arrays.copyOf(tasks, tasks.length), n);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("[%s] %s | expected=%d, actual=%d%n", status, name, expected, actual);
    }

    public static void main(String[] args) {
        verify("standard example with idles", new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2, 8);
        verify("enough variety no idles", new char[]{'A', 'C', 'A', 'B', 'D', 'B'}, 1, 6);
        verify("longer cooldown", new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 3, 10);
        verify("zero cooldown", new char[]{'A', 'A', 'A'}, 0, 3);
        verify("single task", new char[]{'A'}, 5, 1);
    }
}
