package com.example.coding.datastructures.stacks.exercises.optional;

import java.util.Arrays;

/**
 * Implement Queue using Stacks.
 *
 * Design a first-in-first-out (FIFO) queue using only two last-in-first-out (LIFO) stacks,
 * and simulate a sequence of queue operations:
 * - "push": pushes values[i] to the back of the queue (produces no output).
 * - "pop": removes and outputs the front element of the queue (or -1 if empty).
 * - "peek": outputs the front element without removing it (or -1 if empty).
 * - "empty": outputs 1 if the queue is empty, or 0 otherwise.
 *
 * Return an int[] containing the outputs of all "pop", "peek", and
 * "empty" operations in order.
 *
 * Constraints:
 * - 0 <= operations.length == values.length <= 1000
 * - Aim for amortized O(1) time per operation.
 *
 * Examples:
 * Input:  operations = ["push", "push", "peek", "pop", "empty"], values = [1, 2, 0, 0, 0]
 * Output: [1, 1, 0]
 * Explanation: push(1) and push(2) yield queue [1, 2]; peek() returns 1, pop() removes and returns 1 (leaving [2]),
 * and empty() returns 0 because the queue is non-empty.
 *
 * Input:  operations = ["push", "push", "pop", "push", "pop", "pop", "empty"], values = [10, 20, 0, 30, 0, 0, 0]
 * Output: [10, 20, 30, 1]
 * Explanation: push(10), push(20) -> [10, 20]; pop() returns 10 (leaving [20]); push(30) -> [20, 30];
 * two pop() calls return 20 and 30 in FIFO order (leaving []); empty() returns 1.
 *
 * Technique: Stack design / two-stack data structure (Stacks.md -> Patterns -> Design).
 */
public class P01_ImplementQueueUsingStacks {

    /**
     * Simulates a FIFO queue backed by two stacks across the given operations.
     *
     * @param operations array of operation names ("push", "pop", "peek", "empty")
     * @param values     argument array aligned with operations (used for "push")
     * @return outputs from "pop", "peek", and "empty" operations in execution order
     */
    public static int[] executeQueueOperations(String[] operations, int[] values) {
        // TODO: Design a two-stack queue (inStack / outStack) and execute the operations.
        return new int[0];
    }

    public static void main(String[] args) {
        runTest("Basic push, peek, pop, empty",
                new String[]{"push", "push", "peek", "pop", "empty"},
                new int[]{1, 2, 0, 0, 0},
                new int[]{1, 1, 0});

        runTest("Interleaved pushes and pops",
                new String[]{"push", "push", "pop", "push", "pop", "pop", "empty"},
                new int[]{10, 20, 0, 30, 0, 0, 0},
                new int[]{10, 20, 30, 1});

        runTest("Operations on empty queue (edge case)",
                new String[]{"empty", "peek", "pop", "push", "empty", "pop", "empty"},
                new int[]{0, 0, 0, 5, 0, 0, 0},
                new int[]{1, -1, -1, 0, 5, 1});

        runTest("No operations (edge case)",
                new String[]{},
                new int[]{},
                new int[]{});
    }

    private static void runTest(String name, String[] operations, int[] values, int[] expected) {
        int[] actual = executeQueueOperations(operations, values);
        boolean pass = Arrays.equals(actual, expected);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                pass ? "PASS" : "FAIL", name, Arrays.toString(expected), Arrays.toString(actual));
    }
}
