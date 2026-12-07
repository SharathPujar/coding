package com.example.coding.datastructures.arrays.prefixsum.exercises.optional;

/**
 * Gas Station (LeetCode 134).
 *
 * <p>There are {@code n} gas stations along a circular route, where the amount
 * of gas at the {@code i}-th station is {@code gas[i]}. You have a car with an
 * unlimited gas tank and it costs {@code cost[i]} of gas to travel from the
 * {@code i}-th station to its next {@code (i + 1)}-th station. Return the
 * starting gas station's index if you can travel around the circuit once in the
 * clockwise direction, otherwise return {@code -1}. If there exists a solution,
 * it is guaranteed to be unique.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= n == gas.length == cost.length <= 10^5}</li>
 *   <li>{@code 0 <= gas[i], cost[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: gas = [1, 2, 3, 4, 5], cost = [3, 4, 5, 1, 2]
 * Output: 3
 * Explanation: Net gas per step is [-2, -2, -2, +3, +3]; starting at index 3, the tank runs 0 -> 3 -> 6 -> 4 -> 2 -> 0 and finishes the loop.
 *
 * Input: gas = [2, 3, 4], cost = [3, 4, 3]
 * Output: -1
 * Explanation: Total gas is 2 + 3 + 4 = 9 while total cost is 3 + 4 + 3 = 10 (net -1), so no starting station can complete the circuit.
 * </pre>
 *
 * <p>Technique: Prefix Net Surplus + Greedy Start Reset
 * ({@code PrefixSum.md} section: "Applied > With Greedy").
 */
public class GasStation {

    /**
     * Finds the unique starting station index to complete the circular route.
     *
     * @param gas  gas available at each station
     * @param cost gas required to travel from each station to the next
     * @return starting station index, or -1 if impossible
     */
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        // TODO: Track total net surplus and current tank; whenever tank < 0, reset start to i + 1 and tank to 0.
        return -1;
    }

    private static void check(String name, int expected, int actual) {
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " - " + name
                + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("unique valid start", 3, canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}));
        check("impossible circuit", -1, canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}));
        check("single station sufficient", 0, canCompleteCircuit(new int[]{5}, new int[]{4}));
        check("single station insufficient", -1, canCompleteCircuit(new int[]{2}, new int[]{3}));
    }
}
