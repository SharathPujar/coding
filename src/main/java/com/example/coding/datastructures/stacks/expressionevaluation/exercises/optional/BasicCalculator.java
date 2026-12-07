package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Basic Calculator (LeetCode 224).
 *
 * <p>Given a string {@code s} representing a valid arithmetic expression containing
 * non-negative integers, {@code '+'}, {@code '-'}, {@code '('}, {@code ')'}, and spaces,
 * evaluate it and return its integer result. Note that {@code '-'} may also appear as a unary
 * negation operator (e.g., {@code "- (3 + 2)"}).
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s.length <= 3 * 10^5}</li>
 *   <li>{@code s} consists of digits, {@code '+'}, {@code '-'}, {@code '('}, {@code ')'}, and {@code ' '}.</li>
 *   <li>{@code s} represents a valid expression and the result fits in a 32-bit signed integer.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "1 + 1"
 * Output: 2
 * Explanation: Adding 1 and 1 directly yields 2.
 *
 * Input:  "(1+(4+5+2)-3)+(6+8)"
 * Output: 23
 * Explanation: Inner parentheses evaluate first: (4+5+2) = 11, then
 *              (1+11-3) = 9 and (6+8) = 14; finally 9 + 14 = 23.
 * </pre>
 *
 * <p>Technique: Running sign &amp; total with a stack for parenthesized subexpression state
 * (see ExpressionEvaluation.md: "Basic Expression Evaluation — Evaluate a Simple Arithmetic
 * Expression (+ and - only)" &amp; "Evaluate an Expression with Parentheses").
 */
public class BasicCalculator {

    public static int calculate(String s) {
        // TODO: Implement evaluation supporting '+', '-', '(', ')', unary '-', and spaces.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("simple addition", 2, calculate("1 + 1"));
        check("spaces and subtraction", 3, calculate(" 2-1 + 2 "));
        check("nested parentheses", 23, calculate("(1+(4+5+2)-3)+(6+8)"));
        check("unary minus before parens", -12, calculate("- (3 + (4 + 5))"));
        check("single number", 42, calculate("42"));
        check("zero expression", 0, calculate("0 - (0)"));
    }
}
