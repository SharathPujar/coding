package com.example.coding.graphs.datastructures.unionfind.exercises.optional;

import java.util.Arrays;

/**
 * Satisfiability of Equality Equations.
 *
 * Problem: You are given an array of strings equations that represent relationships
 * between variables where each string equations[i] has length 4 and takes one of two forms:
 * "xi==yi" or "xi!=yi", where xi and yi are lowercase English letters.
 * Return true if it is possible to assign integers to variable names so as to satisfy all
 * the given equations, or false otherwise.
 *
 * Constraints:
 * - 1 <= equations.length <= 500
 * - equations[i].length == 4
 *
 * Examples:
 * Input: equations = ["a==b","b!=a"]
 * Output: false
 * Explanation: "a==b" places a and b in the same equivalence class, which directly contradicts "b!=a".
 *
 * Input: equations = ["b==a","a==b"]
 * Output: true
 * Explanation: Both equations merge a and b into one class {a,b}, and there are no "!=" constraints
 * to contradict it.
 *
 * Technique: Usages > Checking Equivalence Relations.
 */
public class P05_SatisfiabilityOfEqualityEquations {

    /**
     * Determines whether all equality and inequality equations can be simultaneously satisfied.
     *
     * @param equations array of 4-character equations
     * @return true if satisfiable; false on contradiction
     */
    public static boolean equationsPossible(String[] equations) {
        // TODO: First union all '==' variable pairs, then verify no '!=' pair shares a representative.
        return false;
    }

    public static void main(String[] args) {
        check("Direct contradiction", new String[]{"a==b", "b!=a"}, false);
        check("Consistent equality", new String[]{"b==a", "a==b"}, true);
        check("Transitive equality", new String[]{"a==b", "b==c", "a==c"}, true);
        check("Transitive contradiction", new String[]{"a==b", "b!=c", "c==a"}, false);
        check("Self inequality", new String[]{"a!=a"}, false);
        check("Independent variables", new String[]{"c==c", "b==d", "x!=z"}, true);
    }

    private static void check(String name, String[] equations, boolean expected) {
        boolean actual = equationsPossible(equations);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.printf("%s [%s] (equations=%s): expected=%b, actual=%b%n",
                status, name, Arrays.toString(equations), expected, actual);
    }
}
