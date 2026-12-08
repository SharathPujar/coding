package com.example.coding.problemsolving.greedyalgorithms.exercises.optional;

/**
 * Maximum Units on a Truck.
 *
 * You are assigned to put some amount of boxes onto one truck. You are given a 2D array
 * boxTypes, where boxTypes[i] = [numberOfBoxes_i, unitsPerBox_i]:
 * numberOfBoxes_i is the number of boxes of type i, and unitsPerBox_i is
 * the number of units in each box of that type. Given an integer truckSize (the maximum
 * total number of boxes the truck can carry), return the maximum total number of units that can
 * be loaded onto the truck.
 *
 * Constraints:
 * - 0 <= boxTypes.length <= 10^3
 * - 1 <= numberOfBoxes_i, unitsPerBox_i <= 10^3
 * - 0 <= truckSize <= 10^6
 *
 * Examples:
 * -
 * Input: boxTypes = [[1,3], [2,2], [3,1]], truckSize = 4
 * Output: 8
 * Explanation: Sorted by units/box descending: take 1 box of 3 units (rem size 3), 2 boxes
 * of 2 units (rem size 1), and 1 of the 3 boxes of 1 unit (rem size 0), totaling
 * 1*3 + 2*2 + 1*1 = 8.
 *
 * -
 * Input: boxTypes = [[5,10], [2,5], [4,7], [3,9]], truckSize = 10
 * Output: 91
 * Explanation: Sort by units/box descending: [5,10], [3,9], [4,7], [2,5]. Take
 * 5 boxes of 10 (50), 3 boxes of 9 (27), and 2 of the 4 boxes of 7 (14), totaling
 * 50 + 27 + 14 = 91.
 *
 * Technique: Greedy Resource Allocation by Unit Value — "4. Resource Allocation (Knapsack
 * Variations)" in GreedyAlgorithms.md.
 */
public class P04_MaximumUnitsOnTruck {

    /**
     * Returns the maximum total units that can fit into truckSize boxes.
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
