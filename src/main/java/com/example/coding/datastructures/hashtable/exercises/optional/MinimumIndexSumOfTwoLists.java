package com.example.coding.datastructures.hashtable.exercises.optional;

import java.util.Arrays;

/**
 * Minimum Index Sum of Two Lists.
 *
 * <p>Given two arrays of unique strings {@code list1} and {@code list2}, find all common strings
 * with the least index sum {@code i + j} where {@code list1[i].equals(list2[j])}. Return the
 * result in any order, or an empty array if there are no common strings.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= list1.length, list2.length &lt;= 1000</li>
 *   <li>All strings in {@code list1} are unique; all strings in {@code list2} are unique.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: list1 = ["Shogun", "Tapioca Express", "Burger King", "KFC"],
 *        list2 = ["KFC", "Shogun", "Burger King"]
 * Output: ["Shogun"]
 * Explanation: Common strings have index sums "Shogun" = 0 + 1 = 1, "KFC" = 3 + 0 = 3, and
 * "Burger King" = 2 + 2 = 4; the smallest sum is 1 for "Shogun".
 *
 * Input: list1 = ["happy", "sad", "good"], list2 = ["sad", "happy", "good"]
 * Output: ["sad", "happy"]
 * Explanation: Index sums are "sad" = 1 + 0 = 1, "happy" = 0 + 1 = 1, and "good" = 2 + 2 = 4;
 * both "sad" and "happy" tie for the minimum sum 1.
 * </pre>
 *
 * <p>Technique: 6. Index Mapping (HashTable.md).
 */
public class MinimumIndexSumOfTwoLists {

    public static String[] findRestaurant(String[] list1, String[] list2) {
        // TODO: Map each string in list1 to its index, then scan list2 to minimize (i + j).
        return new String[0];
    }

    public static void main(String[] args) {
        check(
                "single common",
                findRestaurant(
                        new String[] {"Shogun", "Tapioca Express", "Burger King", "KFC"},
                        new String[] {
                            "Piatti",
                            "The Grill at Torrey Pines",
                            "Hungry Hunter Steakhouse",
                            "Shogun"
                        }),
                new String[] {"Shogun"});
        check(
                "multiple common pick minimum",
                findRestaurant(
                        new String[] {"Shogun", "Tapioca Express", "Burger King", "KFC"},
                        new String[] {"KFC", "Shogun", "Burger King"}),
                new String[] {"Shogun"});
        check(
                "tie on minimum index sum",
                findRestaurant(
                        new String[] {"happy", "sad", "good"},
                        new String[] {"sad", "happy", "good"}),
                new String[] {"sad", "happy"});
        check(
                "no common items",
                findRestaurant(new String[] {"a"}, new String[] {"b"}),
                new String[0]);
    }

    private static void check(String name, String[] actual, String[] expected) {
        String[] normActual = (actual == null) ? null : Arrays.copyOf(actual, actual.length);
        String[] normExpected = Arrays.copyOf(expected, expected.length);
        if (normActual != null) {
            Arrays.sort(normActual);
        }
        Arrays.sort(normExpected);
        boolean pass = Arrays.equals(normActual, normExpected);
        String status = pass ? "PASS" : "FAIL";
        System.out.println(
                status
                        + " ["
                        + name
                        + "] expected="
                        + Arrays.toString(expected)
                        + " actual="
                        + Arrays.toString(actual));
    }
}
