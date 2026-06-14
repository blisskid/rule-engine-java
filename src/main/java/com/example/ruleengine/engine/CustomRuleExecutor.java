package com.example.ruleengine.engine;

import com.example.ruleengine.model.Facts;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CustomRuleExecutor implements RuleExecutor {

    private static final Pattern COMPARISON_PATTERN = Pattern.compile("(.*?)(==|!=|>=|<=|>|<)(.*)");
    private static final Pattern ASSIGNMENT_PATTERN = Pattern.compile("(.*?)=(.*)");
    private static final Pattern PRINTLN_PATTERN = Pattern.compile("System\\.out\\.println\\((.*)\\)");

    @Override
    public boolean evaluate(String expression, Facts facts) {
        Matcher matcher = COMPARISON_PATTERN.matcher(expression);
        if (matcher.find()) {
            String leftExpr = matcher.group(1).trim();
            String operator = matcher.group(2);
            String rightExpr = matcher.group(3).trim();

            Object leftValue = new ExpressionEvaluator(leftExpr, facts).parse();
            Object rightValue = new ExpressionEvaluator(rightExpr, facts).parse();

            return compare(leftValue, operator, rightValue);
        }
        
        // If no comparison operator, evaluate as a boolean (if possible)
        Object result = new ExpressionEvaluator(expression, facts).parse();
        if (result instanceof Boolean) {
            return (Boolean) result;
        }
        return false;
    }

    @Override
    public void execute(String action, Facts facts) {
        action = action.trim();
        
        // Check for System.out.println
        Matcher printlnMatcher = PRINTLN_PATTERN.matcher(action);
        if (printlnMatcher.find()) {
            String expr = printlnMatcher.group(1).trim();
            Object value = new ExpressionEvaluator(expr, facts).parse();
            System.out.println(value);
            return;
        }

        // Check for assignment
        Matcher assignmentMatcher = ASSIGNMENT_PATTERN.matcher(action);
        if (assignmentMatcher.find()) {
            String variableName = assignmentMatcher.group(1).trim();
            String expr = assignmentMatcher.group(2).trim();
            Object value = new ExpressionEvaluator(expr, facts).parse();
            facts.put(variableName, value);
            return;
        }

        // Default: just evaluate the expression
        new ExpressionEvaluator(action, facts).parse();
    }

    private boolean compare(Object left, String operator, Object right) {
        if (left instanceof Number && right instanceof Number) {
            double l = ((Number) left).doubleValue();
            double r = ((Number) right).doubleValue();
            switch (operator) {
                case "==": return l == r;
                case "!=": return l != r;
                case ">":  return l > r;
                case "<":  return l < r;
                case ">=": return l >= r;
                case "<=": return l <= r;
            }
        }
        
        String l = String.valueOf(left);
        String r = String.valueOf(right);
        switch (operator) {
            case "==": return l.equals(r);
            case "!=": return !l.equals(r);
        }
        
        return false;
    }
}
