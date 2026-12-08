package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Evaluate Reverse Polish Notation (LeetCode 150).
 *
 * Given an array of strings tokens representing an arithmetic expression in
 * Reverse Polish Notation (postfix), evaluate the expression and return its integer result.
 * Valid operators are "+", "-", "*", and "/". Each operand
 * may be an integer (possibly negative) or another subexpression. Division between two
 * integers truncates toward zero.
 *
 * Constraints:
 * - 1 <= tokens.length <= 10^4
 * - tokens[i] is an operator or an integer in [-200, 200].
 * - The expression is always valid and division by zero never occurs.
 *
 * Examples:
 * Input:  ["2", "1", "+", "3", "*"]
 * Output: 9
 * Explanation: Push 2, 1; "+" pops them to push 2 + 1 = 3; push 3;
 * "*" pops 3 and 3 to yield 3 * 3 = 9.
 *
 * Input:  ["4", "13", "5", "/", "+"]
 * Output: 6
 * Explanation: Push 4, 13, 5; "/" pops 13 and 5 for truncating division
 * 13 / 5 = 2; "+" pops 4 and 2 to yield 4 + 2 = 6.
 *
 * Technique: Stack-based postfix evaluation
 * (see ExpressionEvaluation.md: "Intermediate Expression Evaluation — Evaluate a Postfix Expression").
 */
public class P05_EvaluateReversePolishNotation {

    public static int evalRPN(String[] tokens) {
        // TODO: Implement stack-based Reverse Polish Notation evaluation.
        return 0;
    }

    private static void check(String name, int expected, int actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("add then multiply", 9, evalRPN(new String[]{"2", "1", "+", "3", "*"}));
        check("truncating division", 6, evalRPN(new String[]{"4", "13", "5", "/", "+"}));
        check("negative operands and nested ops", 22,
                evalRPN(new String[]{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"}));
        check("md example", 13, evalRPN(new String[]{"3", "5", "2", "*", "+"}));
        check("single negative token", -42, evalRPN(new String[]{"-42"}));
    }
}
