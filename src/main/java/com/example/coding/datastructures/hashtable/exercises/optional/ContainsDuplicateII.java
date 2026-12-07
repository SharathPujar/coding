package com.example.coding.datastructures.hashtable.exercises.optional;

/**
 * Contains Duplicate II.
 *
 * <p>Given an integer array {@code nums} and an integer {@code k}, return {@code true} if there
 * are two distinct indices {@code i} and {@code j} in the array such that {@code nums[i] ==
 * nums[j]} and {@code abs(i - j) <= k}.
 *
 * <p>Constraints:
 * <ul>
 *   <li>0 &lt;= nums.length &lt;= 10^5</li>
 *   <li>-10^9 &lt;= nums[i] &lt;= 10^9</li>
 *   <li>0 &lt;= k &lt;= 10^5</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: nums = [1, 2, 3, 1], k = 3
 * Output: true
 * Explanation: nums[0] == nums[3] == 1, and the index distance |0 - 3| = 3 is within k = 3.
 *
 * Input: nums = [1, 2, 3, 1, 2, 3], k = 2
 * Output: false
 * Explanation: Equal pairs are at indices (0, 3) for 1, (1, 4) for 2, and (2, 5) for 3;
 * each pair has distance 3, which exceeds k = 2.
 * </pre>
 *
 * <p>Technique: 6. Index Mapping (HashTable.md).
 */
public class ContainsDuplicateII {

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        // TODO: Map value -> most recent index and check whether (i - lastIndex) <= k.
        return false;
    }

    public static void main(String[] args) {
        check("within k", containsNearbyDuplicate(new int[] {1, 2, 3, 1}, 3), true);
        check("adjacent duplicate", containsNearbyDuplicate(new int[] {1, 0, 1, 1}, 1), true);
        check("too far apart", containsNearbyDuplicate(new int[] {1, 2, 3, 1, 2, 3}, 2), false);
        check("k is zero", containsNearbyDuplicate(new int[] {1, 1}, 0), false);
        check("empty array", containsNearbyDuplicate(new int[0], 3), false);
    }

    private static void check(String name, boolean actual, boolean expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
