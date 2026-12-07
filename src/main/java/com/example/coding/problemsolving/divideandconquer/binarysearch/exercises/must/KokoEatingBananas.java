package com.example.coding.problemsolving.divideandconquer.binarysearch.exercises.must;

/**
 * Koko Eating Bananas.
 *
 * <p>Koko loves to eat bananas. There are {@code n} piles of bananas, where the {@code i}-th pile
 * has {@code piles[i]} bananas. The guards have gone and will come back in {@code h} hours. Koko
 * can decide her bananas-per-hour eating speed {@code k}. Each hour, she chooses one pile and eats
 * {@code k} bananas from it (if the pile has fewer than {@code k} bananas, she eats all of them
 * and does not eat any more during that hour). Return the minimum integer {@code k} such that she
 * can eat all the bananas within {@code h} hours.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= piles.length <= 10^4}</li>
 *   <li>{@code piles.length <= h <= 10^9}</li>
 *   <li>{@code 1 <= piles[i] <= 10^9}</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 *   Input: piles = [3, 6, 7, 11], h = 8
 *   Output: 4
 *   Explanation: At k = 4, hours per pile are ceil(3/4) + ceil(6/4) + ceil(7/4) + ceil(11/4) = 1 + 2 + 2 + 3 = 8 <= 8.
 *   At k = 3, hours total 1 + 2 + 3 + 4 = 10 > 8, so 4 is the minimum feasible speed.
 *
 *   Input: piles = [30, 11, 23, 4, 20], h = 5
 *   Output: 30
 *   Explanation: With 5 piles and h = 5 hours, each pile must take 1 hour, requiring k >= max(piles) = 30.
 *   At k = 29, the 30-banana pile takes 2 hours, raising the total to 6 > 5 hours.
 * </pre>
 *
 * <p>Technique: Binary Search on Answer — Lower Bound with Feasibility Predicate
 * (see {@code BinarySearch.md} — section "Binary Search", "Koko Eating Bananas").
 */
public class KokoEatingBananas {

    public static int minEatingSpeed(int[] piles, int h) {
        // TODO: implement binary search on eating speed k with canFinishInHHours predicate
        return -1;
    }

    public static void main(String[] args) {
        check("standard case", new int[]{3, 6, 7, 11}, 8, 4);
        check("exact hours equals pile count", new int[]{30, 11, 23, 4, 20}, 5, 30);
        check("one extra hour", new int[]{30, 11, 23, 4, 20}, 6, 23);
        check("large single pile", new int[]{1_000_000_000}, 2, 500_000_000);
        check("minimum speed 1", new int[]{1, 1, 1, 1}, 4, 1);
    }

    private static void check(String name, int[] piles, int h, int expected) {
        int actual = minEatingSpeed(piles, h);
        boolean pass = actual == expected;
        System.out.printf("[%s] %s | expected=%d, actual=%d%n",
                pass ? "PASS" : "FAIL", name, expected, actual);
    }
}
