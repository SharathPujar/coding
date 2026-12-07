package com.example.coding.problemsolving.greedyalgorithms.exercises;

/**
 * Minimum Cost to Connect Ropes.
 *
 * <p>You are given {@code n} ropes with lengths given in {@code ropes}. You can connect any two
 * ropes of lengths {@code a} and {@code b} into one rope of length {@code a + b} at a cost of
 * {@code a + b}. Repeat until only one rope remains. Return the minimum total cost to connect all
 * ropes. If there are 0 or 1 ropes, no connections are needed so the cost is {@code 0}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= ropes.length <= 10^4}</li>
 *   <li>{@code 1 <= ropes[i] <= 10^4}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code ropes = [4, 3, 2, 6]} -&gt; {@code 29} (2+3=5, 4+5=9, 6+9=15; total 5+9+15 = 29)</li>
 *   <li>{@code ropes = [1, 2, 3, 4, 5]} -&gt; {@code 33}</li>
 * </ul>
 *
 * <p>Technique: Optimal Merge Pattern (Huffman-style Min-Heap) — "3. Encoding &amp; Compression"
 * in GreedyAlgorithms.md.
 */
public class MinimumCostToConnectRopes {

    /**
     * Returns the minimum total cost to connect all ropes into a single rope.
     *
     * @param ropes array of rope lengths
     * @return minimum total connection cost
     */
    public static int minCost(int[] ropes) {
        // TODO: Repeatedly extract and merge the two shortest ropes using a PriorityQueue.
        return 0;
    }

    private static void check(String name, int[] ropes, int expected) {
        int actual = minCost(ropes);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("standard example", new int[]{4, 3, 2, 6}, 29);
        check("five ropes", new int[]{1, 2, 3, 4, 5}, 33);
        check("two equal ropes", new int[]{5, 5}, 10);
        check("single rope", new int[]{10}, 0);
        check("empty input", new int[]{}, 0);
    }
}
