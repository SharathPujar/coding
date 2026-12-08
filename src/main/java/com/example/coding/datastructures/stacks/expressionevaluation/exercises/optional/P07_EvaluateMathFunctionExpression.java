package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Evaluate Arithmetic Expressions with Mathematical Functions.
 *
 * Given a valid expression string containing numbers (integers or decimals), arithmetic
 * operators '+', '-', '*', '/', parentheses '(',
 * ')', spaces, and unary functions sin(x), cos(x), log(x)
 * (base-10 logarithm), and sqrt(x), evaluate the expression and return its
 * double result. Note that sin and cos take angles in degrees.
 *
 * Constraints:
 * - 1 <= expression.length() <= 10^4
 * - Function arguments may themselves be arbitrary subexpressions (e.g., sqrt(9 + 16)).
 * - Standard operator precedence applies: '*', '/' before '+', '-'.
 *
 * Examples:
 * Input:  "sin(30) + log(10) + sqrt(25)"
 * Output: 6.5
 * Explanation: sin(30 degrees) = 0.5, base-10 log(10) = 1.0, and
 * sqrt(25) = 5.0; summing them gives 0.5 + 1.0 + 5.0 = 6.5.
 *
 * Input:  "sqrt(9 + 16) * 2"
 * Output: 10.0
 * Explanation: The inner argument 9 + 16 = 25 is evaluated first, giving
 * sqrt(25) = 5.0, and then 5.0 * 2 = 10.0.
 *
 * Technique: Recursive descent / recursive expression parsing with a function lookup map
 * (see ExpressionEvaluation.md: "Advanced Expression Evaluation — Evaluate Expressions with
 * Functions (sin, cos, log, etc.)").
 */
public class P07_EvaluateMathFunctionExpression {

    public static double evaluate(String expression) {
        // TODO: Implement recursive/stack parser supporting '+', '-', '*', '/', '()', sin, cos, log, sqrt.
        return 0.0;
    }

    private static void check(String name, double expected, double actual) {
        boolean pass = Math.abs(expected - actual) <= 1e-6;
        String status = pass ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("md example", 6.5, evaluate("sin(30) + log(10) + sqrt(25)"));
        check("precedence with functions", 6.0, evaluate("cos(60) * 4 + sqrt(16)"));
        check("nested expression in function", 10.0, evaluate("sqrt(9 + 16) * 2"));
        check("trig and log combination", 2.0, evaluate("log(100) + sin(90) - cos(0)"));
        check("parentheses and function", 10.0, evaluate("(2 + 3) * sqrt(4)"));
    }
}
