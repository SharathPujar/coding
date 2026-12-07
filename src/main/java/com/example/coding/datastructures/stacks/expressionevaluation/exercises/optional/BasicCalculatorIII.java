package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Basic Calculator III (LeetCode 772).
 *
 * <p>Given a string {@code s} representing a valid arithmetic expression containing
 * non-negative integers, {@code '+'}, {@code '-'}, {@code '*'}, {@code '/'}, {@code '('},
 * {@code ')'}, and spaces, evaluate the expression and return its integer value. Integer
 * division should truncate toward zero.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= s.length <= 10^4}</li>
 *   <li>{@code s} is guaranteed to be a valid expression.</li>
 *   <li>Division by zero will not occur; results fit in a 32-bit signed integer.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "(3+(5-2)*2)"
 * Output: 9
 * Explanation: Inside the outer parentheses, (5 - 2) = 3, then
 *              3 * 2 = 6 (higher precedence than '+'), and 3 + 6 = 9.
 *
 * Input:  "2*(5+5*2)/3+(6/2+8)"
 * Output: 21
 * Explanation: (5+5*2) = 5 + 10 = 15 so 2 * 15 / 3 = 10, and
 *              (6/2+8) = 3 + 8 = 11; finally 10 + 11 = 21.
 * </pre>
 *
 * <p>Technique: Two-stack (operands &amp; operators) or recursive evaluation with parentheses
 * (see ExpressionEvaluation.md: "Basic Expression Evaluation — Evaluate an Expression with
 * Parentheses (+, -, *, /, ())").
 */
public class BasicCalculatorIII {

    public static int calculate(String s) {
        // TODO: Implement expression evaluation supporting '+', '-', '*', '/', '(', ')', and spaces.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("simple addition", 2, calculate("1+1"));
        check("precedence no parens", 4, calculate("6-4/2"));
        check("nested parens and precedence", 21, calculate("2*(5+5*2)/3+(6/2+8)"));
        check("md example", 9, calculate("(3+(5-2)*2)"));
        check("negative intermediate", -12, calculate("(2+6*3+5-(3*14/7+2)*5)+3"));
        check("single number", 42, calculate("42"));
    }
}
