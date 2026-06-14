package com.example.ruleengine.engine;

import com.example.ruleengine.model.Facts;
import java.util.Map;

/**
 * A simple recursive descent parser for arithmetic expressions.
 * Supports +, -, *, /, (), numbers, and fact lookups.
 */
public class ExpressionEvaluator {

    private final String expression;
    private int pos = -1;
    private int ch;
    private final Facts facts;

    public ExpressionEvaluator(String expression, Facts facts) {
        this.expression = expression;
        this.facts = facts;
    }

    private void nextChar() {
        ch = (++pos < expression.length()) ? expression.charAt(pos) : -1;
    }

    private boolean eat(int charToEat) {
        while (ch == ' ') nextChar();
        if (ch == charToEat) {
            nextChar();
            return true;
        }
        return false;
    }

    public Object parse() {
        nextChar();
        Object x = parseExpression();
        if (pos < expression.length()) throw new RuntimeException("Unexpected: " + (char) ch);
        return x;
    }

    // Grammar:
    // expression = term | expression `+` term | expression `-` term
    // term       = factor | term `*` factor | term `/` factor
    // factor     = `+` factor | `-` factor | `(` expression `)` | number | variable | string

    private Object parseExpression() {
        Object x = parseTerm();
        for (;;) {
            if (eat('+')) {
                Object y = parseTerm();
                x = add(x, y);
            } else if (eat('-')) {
                Object y = parseTerm();
                x = subtract(x, y);
            } else {
                return x;
            }
        }
    }

    private Object parseTerm() {
        Object x = parseFactor();
        for (;;) {
            if (eat('*')) {
                Object y = parseFactor();
                x = multiply(x, y);
            } else if (eat('/')) {
                Object y = parseFactor();
                x = divide(x, y);
            } else {
                return x;
            }
        }
    }

    private Object parseFactor() {
        if (eat('+')) return parseFactor(); // unary plus
        if (eat('-')) return negate(parseFactor()); // unary minus

        Object x;
        int startPos = this.pos;
        if (eat('(')) { // parentheses
            x = parseExpression();
            eat(')');
        } else if ((ch >= '0' && ch <= '9') || ch == '.') { // numbers
            while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
            x = Double.parseDouble(expression.substring(startPos, this.pos));
        } else if (ch == '\'' || ch == '\"') { // strings
            int quote = ch;
            nextChar();
            startPos = this.pos;
            while (ch != -1 && ch != quote) nextChar();
            x = expression.substring(startPos, this.pos);
            nextChar();
        } else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || ch == '_') { // variables
            while ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9') || ch == '_') nextChar();
            String name = expression.substring(startPos, this.pos);
            if (name.equals("System.out.println")) {
                // Special case for action parsing, but here we just return the name if it's not a function call in expression
                x = name;
            } else {
                x = facts.get(name);
                if (x == null && !facts.asMap().containsKey(name)) {
                   // If it's not in facts, maybe it's a literal or part of something else
                   x = name;
                }
            }
        } else {
            throw new RuntimeException("Unexpected: " + (char) ch);
        }

        return x;
    }

    private Object add(Object a, Object b) {
        if (a instanceof Number && b instanceof Number) {
            return ((Number) a).doubleValue() + ((Number) b).doubleValue();
        }
        return String.valueOf(a) + String.valueOf(b);
    }

    private Object subtract(Object a, Object b) {
        return ((Number) a).doubleValue() - ((Number) b).doubleValue();
    }

    private Object multiply(Object a, Object b) {
        return ((Number) a).doubleValue() * ((Number) b).doubleValue();
    }

    private Object divide(Object a, Object b) {
        return ((Number) a).doubleValue() / ((Number) b).doubleValue();
    }

    private Object negate(Object a) {
        return -((Number) a).doubleValue();
    }
}
