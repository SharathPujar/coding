package com.example.coding.problemsolving.backtrackcompletesearch.exercises.optional;

/**
 * Letter Tile Possibilities (LeetCode 1079).
 *
 * You have n tiles, where each tile has one letter tiles[i] printed on it.
 * Return the number of possible non-empty sequences of letters you can make using the letters
 * printed on those tiles.
 *
 * Constraints:
 * - 0 <= tiles.length <= 7
 * - tiles consists of uppercase English letters.
 *
 * Examples:
 * Input: tiles = "AAB"
 * Output: 8
 * Explanation: With counts {A: 2, B: 1}, deduplicating per position yields 2 length-1 ("A", "B"),
 * 3 length-2 ("AA", "AB", "BA"), and 3 length-3 ("AAB", "ABA", "BAA") sequences, totaling 8.
 *
 * Input: tiles = "AAABBC"
 * Output: 188
 * Explanation: With counts {A: 3, B: 2, C: 1}, summing distinct arrangements across lengths 1..6
 * gives 3 + 8 + 19 + 38 + 60 + 60 = 188 unique non-empty sequences.
 *
 * Technique practised: Permutation backtracking with duplicate handling across variable-length
 * sequences (BacktrackCompleteSearch.md, section "Backtracking" — Permutations II pattern).
 */
public class P03_LetterTilePossibilities {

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
