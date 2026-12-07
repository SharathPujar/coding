package com.example.coding.datastructures.hashtable.exercises;

/**
 * Climbing Stairs (Memoized Recursion).
 *
 * <p>You are climbing a staircase that takes {@code n} steps to reach the top. Each time you can
 * either climb {@code 1} or {@code 2} steps. Return the number of distinct ways you can climb to
 * the top.
 *
 * <p>Constraints:
 * <ul>
 *   <li>1 &lt;= n &lt;= 45</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: n = 2 -> Output: 2  (1+1, 2)
 * Input: n = 3 -> Output: 3  (1+1+1, 1+2, 2+1)
 * </pre>
 *
 * <p>Technique: 9. HashMap as Cache (HashTable.md).
 */
public class ClimbingStairs {

    public static int climbStairs(int n) {
        // TODO: Use a HashMap<Integer, Integer> memo cache to avoid recomputing subproblems.
        return 0;
    }

    public static void main(String[] args) {
        check("n = 1", climbStairs(1), 1);
        check("n = 2", climbStairs(2), 2);
        check("n = 3", climbStairs(3), 3);
        check("n = 5", climbStairs(5), 8);
        check("n = 10", climbStairs(10), 89);
        check("n = 45 (requires memoization)", climbStairs(45), 1836311903);
    }

    private static void check(String name, int actual, int expected) {
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(status + " [" + name + "] expected=" + expected + " actual=" + actual);
    }
}
