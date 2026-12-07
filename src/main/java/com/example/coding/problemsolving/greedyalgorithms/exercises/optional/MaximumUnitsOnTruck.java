package com.example.coding.problemsolving.greedyalgorithms.exercises.optional;

/**
 * Maximum Units on a Truck.
 *
 * <p>You are assigned to put some amount of boxes onto one truck. You are given a 2D array
 * {@code boxTypes}, where {@code boxTypes[i] = [numberOfBoxes_i, unitsPerBox_i]}:
 * {@code numberOfBoxes_i} is the number of boxes of type {@code i}, and {@code unitsPerBox_i} is
 * the number of units in each box of that type. Given an integer {@code truckSize} (the maximum
 * total number of boxes the truck can carry), return the maximum total number of units that can
 * be loaded onto the truck.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= boxTypes.length <= 10^3}</li>
 *   <li>{@code 1 <= numberOfBoxes_i, unitsPerBox_i <= 10^3}</li>
 *   <li>{@code 0 <= truckSize <= 10^6}</li>
 * </ul>
 *
 * <p>Examples:
 * <ul>
 *   <li>
 *       Input: {@code boxTypes = [[1,3], [2,2], [3,1]]}, {@code truckSize = 4}<br>
 *       Output: {@code 8}<br>
 *       Explanation: Sorted by units/box descending: take 1 box of 3 units (rem size 3), 2 boxes
 *       of 2 units (rem size 1), and 1 of the 3 boxes of 1 unit (rem size 0), totaling
 *       {@code 1*3 + 2*2 + 1*1 = 8}.
 *   </li>
 *   <li>
 *       Input: {@code boxTypes = [[5,10], [2,5], [4,7], [3,9]]}, {@code truckSize = 10}<br>
 *       Output: {@code 91}<br>
 *       Explanation: Sort by units/box descending: {@code [5,10], [3,9], [4,7], [2,5]}. Take
 *       5 boxes of 10 (50), 3 boxes of 9 (27), and 2 of the 4 boxes of 7 (14), totaling
 *       50 + 27 + 14 = 91.
 *   </li>
 * </ul>
 *
 * <p>Technique: Greedy Resource Allocation by Unit Value — "4. Resource Allocation (Knapsack
 * Variations)" in GreedyAlgorithms.md.
 */
public class MaximumUnitsOnTruck {

    /**
     * Returns the maximum total units that can fit into {@code truckSize} boxes.
     *
     * @param boxTypes  array of [numberOfBoxes, unitsPerBox]
     * @param truckSize maximum number of boxes the truck can hold
     * @return maximum total units
     */
    public static int maximumUnits(int[][] boxTypes, int truckSize) {
        // TODO: Sort boxTypes by unitsPerBox descending and load boxes greedily up to truckSize.
        return 0;
    }

    private static void check(String name, int[][] boxTypes, int truckSize, int expected) {
        int actual = maximumUnits(boxTypes, truckSize);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("basic example", new int[][]{{1, 3}, {2, 2}, {3, 1}}, 4, 8);
        check("larger example", new int[][]{{5, 10}, {2, 5}, {4, 7}, {3, 9}}, 10, 91);
        check("truck larger than all boxes", new int[][]{{2, 4}, {3, 5}}, 100, 23);
        check("zero truck size", new int[][]{{2, 4}, {3, 5}}, 0, 0);
        check("empty boxTypes", new int[][]{}, 5, 0);
    }
}
