package com.example.coding.datastructures.stacks.expressionevaluation.exercises.optional;

import java.util.*;

/**
 * Parsing A Boolean Expression (LeetCode 1106).
 *
 * <p>A boolean expression is an expression that evaluates to either {@code true} or {@code false}.
 * It can be in one of the following shapes:
 * <ul>
 *   <li>{@code 't'} that evaluates to {@code true}.</li>
 *   <li>{@code 'f'} that evaluates to {@code false}.</li>
 *   <li>{@code '!(subExpr)'} that evaluates to the logical NOT of the inner expression.</li>
 *   <li>{@code '&(subExpr1, subExpr2, ...)'} that evaluates to the logical AND of 1 or more inner expressions.</li>
 *   <li>{@code '|(subExpr1, subExpr2, ...)'} that evaluates to the logical OR of 1 or more inner expressions.</li>
 * </ul>
 * Given a string {@code expression} representing a valid boolean expression, return its evaluation result.
 *
 * <p>Constraints:
 * <ul>
 *   <li>{@code 1 <= expression.length() <= 2 * 10^4}</li>
 *   <li>{@code expression} is guaranteed to be a valid boolean expression.</li>
 * </ul>
 *
 * <p>Examples:
 * <pre>
 * Input:  "&(|(f))"
 * Output: false
 * Explanation: The inner OR |(f) evaluates to false, and the outer
 *              AND &(false) evaluates to false.
 *
 * Input:  "|(f,f,f,t)"
 * Output: true
 * Explanation: Logical OR over [false, false, false, true] returns true
 *              because at least one inner expression is 't'.
 *
 * Input:  "!(&(f,t))"
 * Output: true
 * Explanation: The inner AND &(f,t) evaluates to false, and the outer
 *              NOT !(false) negates it to true.
 * </pre>
 *
 * <p>Technique: Stack-based or recursive parsing of nested boolean operators
 * (see ExpressionEvaluation.md: "Advanced Expression Evaluation — Evaluate Boolean Expressions").
 */
public class ParseBooleanExpression {

    public static boolean parseBoolExpr(String expression) {
        // TODO: Implement stack or recursive evaluation of boolean expression.
        return false;
    }

    private static void check(String name, boolean expected, boolean actual) {
        String status = (expected == actual) ? "PASS" : "FAIL";
        System.out.println(status + " | " + name + " | expected=" + expected + ", actual=" + actual);
    }

    public static void main(String[] args) {
        check("single nested OR inside AND", false, parseBoolExpr("&(|(f))"));
        check("multi-arg OR", true, parseBoolExpr("|(f,f,f,t)"));
        check("NOT of AND", true, parseBoolExpr("!(&(f,t))"));
        check("mixed nested expressions", true, parseBoolExpr("|(f,&(t,t),!(t))"));
        check("literal true", true, parseBoolExpr("t"));
        check("literal false", false, parseBoolExpr("f"));
    }
}
