package com.example.ruleengine.engine;

import com.example.ruleengine.model.Facts;

public interface RuleExecutor {
    boolean evaluate(String expression, Facts facts);
    void execute(String action, Facts facts);
}
