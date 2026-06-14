package com.example.ruleengine;

import com.example.ruleengine.engine.DefaultRuleEngine;
import com.example.ruleengine.loader.JsonRuleLoader;
import com.example.ruleengine.model.Facts;
import com.example.ruleengine.model.Rule;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. Load rules
            JsonRuleLoader loader = new JsonRuleLoader();
            List<Rule> rules = loader.loadRules("src/main/resources/rules.json");
            System.out.println("Loaded " + rules.size() + " rules.");

            // 2. Prepare facts
            Facts facts = new Facts();
            facts.put("orderTotal", 1500);
            facts.put("orderStatus", "NEW");
            System.out.println("Initial Facts: " + facts);

            // 3. Fire engine
            DefaultRuleEngine engine = new DefaultRuleEngine();
            engine.fire(rules, facts);

            // 4. Check results
            System.out.println("Updated Facts: " + facts);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
