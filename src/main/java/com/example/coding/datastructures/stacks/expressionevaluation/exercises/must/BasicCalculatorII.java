package com.example.coding.datastructures.stacks.expressionevaluation.exercises.must;

import java.util.*;

/**
 * Basic Calculator II (LeetCode 227).
 *
 * <p>Given a string {@code s} representing an arithmetic expression containing non-negative
 * integers, {@code '+'}, {@code '-'}, {@code '*'}, {@code '/'}, and spaces, evaluate the
 * expression respecting standard operator precedence ({@code '*'} and {@code '/'} before
 * {@code '+'} and {@code '-'}). Integer division should truncate toward zero.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s.length <= 3 * 10^5}</li>
 *   <li>{@code s} is a valid expression with non-negative integers and operators {@code +, -, *, /}.</li>
 *   <li>Division by zero will not occur; intermediate and final results fit in a 32-bit signed integer.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "3+2*2"
 * Output: 7
 * Explanation: '*' has higher precedence than '+', so 2 * 2 = 4 is
 *              evaluated first, then 3 + 4 = 7.
 *
 * Input:  "10+2*6-4/2"
 * Output: 20
 * Explanation: Multiplication and division run first (2 * 6 = 12,
 *              4 / 2 = 2), leaving 10 + 12 - 2 = 20.
 * </pre>
 *
 * <p>Technique: Single-stack operator precedence evaluation
 * (see ExpressionEvaluation.md: "Basic Expression Evaluation — Evaluate an Arithmetic Expression
 * with +, -, *, /").
 */
public class BasicCalculatorII {

    public static int calculate(String s) {
        // TODO: Implement stack-based evaluation respecting '*', '/' precedence over '+', '-'.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("precedence multiplication", 7, calculate("3+2*2"));
        check("integer division", 1, calculate(" 3/2 "));
        check("mixed with spaces", 5, calculate(" 3+5 / 2 "));
        check("multi-digit mixed ops", 20, calculate("10+2*6-4/2"));
        check("subtraction and division", 13, calculate("14-3/2"));
        check("single zero", 0, calculate("0"));
    }
}
