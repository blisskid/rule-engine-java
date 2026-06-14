package com.example.ruleengine.engine;

import com.example.ruleengine.model.Facts;
import com.example.ruleengine.model.Rule;
import java.util.Comparator;
import java.util.List;

public class DefaultRuleEngine {
    private final RuleExecutor executor = new CustomRuleExecutor();

    public void fire(List<Rule> rules, Facts facts) {
        rules.stream()
                .sorted(Comparator.comparingInt(Rule::getPriority))
                .forEach(rule -> {
                    if (executor.evaluate(rule.getCondition(), facts)) {
                        System.out.println("Rule fired: " + rule.getName());
                        rule.getActions().forEach(action -> executor.execute(action, facts));
                    }
                });
    }
}
