package com.example.coding.datastructures.stacks.exercises.optional;

import java.util.Arrays;

/**
 * Design a Stack With Increment Operation.
 *
 * <p>Design a bounded stack that supports a maximum size {@code maxSize} and executes a sequence
 * of operations:
 * <ul>
 *   <li>{@code "push"} ({@code args[i] = {x}}): pushes {@code x} onto the stack if the current size
 *       is less than {@code maxSize}; otherwise does nothing.</li>
 *   <li>{@code "pop"} ({@code args[i] = {}}): pops and returns the top of the stack, or {@code -1}
 *       if the stack is empty.</li>
 *   <li>{@code "increment"} ({@code args[i] = {k, val}}): increments the bottom {@code k} elements
 *       of the stack by {@code val}. If there are fewer than {@code k} elements, increments all
 *       elements in the stack.</li>
 * </ul>
 *
 * <p>Return an {@code int[]} containing the result of every {@code "pop"} operation in order.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= maxSize <= 1000}</li>
 *   <li>{@code 0 <= operations.length == args.length <= 1000}</li>
 *   <li>Can be solved in {@code O(1)} time per operation using lazy increment offsets.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  maxSize = 3,
 *         operations = ["push", "push", "pop", "push", "push", "push", "increment", "increment", "pop", "pop", "pop", "pop"],
 *         args = [[1], [2], [], [2], [3], [4], [5, 100], [2, 100], [], [], [], []]
 * Output: [2, 103, 202, 201, -1]
 * Explanation: push(1), push(2) -> [1, 2]; pop() -> 2 ([1]); push(2), push(3) -> [1, 2, 3]; push(4) is ignored (maxSize=3);
 *              increment(5, 100) updates all 3 -> [101, 102, 103]; increment(2, 100) updates bottom 2 -> [201, 202, 103];
 *              four pops return 103, 202, 201, and -1 (empty).
 *
 * Input:  maxSize = 4,
 *         operations = ["push", "push", "increment", "increment", "push", "pop", "pop", "pop"],
 *         args = [[5], [10], [0, 50], [1, 7], [20], [], [], []]
 * Output: [20, 10, 12]
 * Explanation: push(5), push(10) -> [5, 10]; increment(0, 50) affects 0 elements; increment(1, 7) adds 7 to bottom element
 *              -> [12, 10]; push(20) -> [12, 10, 20]; three pops return 20, 10, and 12.
 * </pre>
 *
 * <p>Technique: Stack design / O(1) auxiliary state tracking (Stacks.md -> Patterns -> Design).
 */
public class StackWithIncrement {

    /**
     * Executes operations on a bounded stack supporting bottom-k increments.
     *
     * @param maxSize    maximum capacity of the stack
     * @param operations array of operation names ("push", "pop", "increment")
     * @param args       arguments for each corresponding operation
     * @return results of all "pop" operations in execution order
     */
    public static int[] executeOperations(int maxSize, String[] operations, int[][] args) {
        // TODO: Implement the bounded stack with increment (consider O(1) lazy propagation).
        return new int[0];
    }

    public static void main(String[] args) {
        runTest("Capacity limit, increments, and empty pop",
                3,
                new String[]{"push", "push", "pop", "push", "push", "push", "increment", "increment",
                        "pop", "pop", "pop", "pop"},
                new int[][]{{1}, {2}, {}, {2}, {3}, {4}, {5, 100}, {2, 100}, {}, {}, {}, {}},
                new int[]{2, 103, 202, 201, -1});

        runTest("Zero capacity stack (edge case)",
                0,
                new String[]{"push", "pop", "increment", "pop"},
                new int[][]{{10}, {}, {2, 5}, {}},
                new int[]{-1, -1});

        runTest("Zero k increment and push after increment",
                4,
                new String[]{"push", "push", "increment", "increment", "push", "pop", "pop", "pop"},
                new int[][]{{5}, {10}, {0, 50}, {1, 7}, {20}, {}, {}, {}},
                new int[]{20, 10, 12});

        runTest("No pop operations (edge case)",
                2,
                new String[]{"push", "increment"},
                new int[][]{{1}, {1, 5}},
                new int[]{});
    }

    private static void runTest(String name, int maxSize, String[] operations, int[][] opArgs,
                                int[] expected) {
        int[] actual = executeOperations(maxSize, operations, opArgs);
        boolean pass = Arrays.equals(actual, expected);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                pass ? "PASS" : "FAIL", name, Arrays.toString(expected), Arrays.toString(actual));
    }
}
