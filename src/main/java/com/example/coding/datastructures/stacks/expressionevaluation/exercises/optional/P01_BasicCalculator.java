package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Basic Calculator (LeetCode 224).
 *
 * Given a string s representing a valid arithmetic expression containing
 * non-negative integers, '+', '-', '(', ')', and spaces,
 * evaluate it and return its integer result. Note that '-' may also appear as a unary
 * negation operator (e.g., "- (3 + 2)").
 *
 * Constraints:
 * - 1 <= s.length <= 3 * 10^5
 * - s consists of digits, '+', '-', '(', ')', and ' '.
 * - s represents a valid expression and the result fits in a 32-bit signed integer.
 *
 * Examples:
 * Input:  "1 + 1"
 * Output: 2
 * Explanation: Adding 1 and 1 directly yields 2.
 *
 * Input:  "(1+(4+5+2)-3)+(6+8)"
 * Output: 23
 * Explanation: Inner parentheses evaluate first: (4+5+2) = 11, then
 * (1+11-3) = 9 and (6+8) = 14; finally 9 + 14 = 23.
 *
 * Technique: Running sign & total with a stack for parenthesized subexpression state
 * (see ExpressionEvaluation.md: "Basic Expression Evaluation — Evaluate a Simple Arithmetic
 * Expression (+ and - only)" & "Evaluate an Expression with Parentheses").
 */
public class P01_BasicCalculator {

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
