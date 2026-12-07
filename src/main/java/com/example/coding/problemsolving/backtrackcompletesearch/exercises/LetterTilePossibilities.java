package com.example.coding.problemsolving.backtrackcompletesearch.exercises;

/**
 * Letter Tile Possibilities (LeetCode 1079).
 *
 * <p>You have {@code n} tiles, where each tile has one letter {@code tiles[i]} printed on it.
 * Return the number of possible non-empty sequences of letters you can make using the letters
 * printed on those tiles.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 0 <= tiles.length <= 7}</li>
 *   <li>{@code tiles} consists of uppercase English letters.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input: tiles = "AAB"
 * Output: 8
 * Explanation: "A", "B", "AA", "AB", "BA", "AAB", "ABA", "BAA".
 *
 * Input: tiles = "AAABBC"
 * Output: 188
 * </pre>
 *
 * <p>Technique practised: Permutation backtracking with duplicate handling across variable-length
 * sequences ({@code BacktrackCompleteSearch.md}, section "Backtracking" — Permutations II pattern).
 */
public class LetterTilePossibilities {

    public static int numTilePossibilities(String tiles) {
        // TODO: sort characters or count frequencies and backtrack to count distinct sequences
        return 0;
    }

    private static void check(String name, String tiles, int expected) {
        int actual = numTilePossibilities(tiles);
        boolean pass = expected == actual;
        System.out.println((pass ? "PASS" : "FAIL") + " | " + name
                + " | expected=" + expected + " | actual=" + actual);
    }

    public static void main(String[] args) {
        check("AAB", "AAB", 8);
        check("AAABBC", "AAABBC", 188);
        check("all identical", "AAA", 3);
        check("single tile", "V", 1);
        check("empty tiles", "", 0);
    }
}
