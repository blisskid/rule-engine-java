package com.example.ruleengine.model;

import java.util.ArrayList;
import java.util.List;

public class Rule {
    private String name;
    private String description;
    private int priority;
    private String condition;
    private List<String> actions = new ArrayList<>();

    // Default constructor for Jackson
    public Rule() {}

    public Rule(String name, String description, int priority, String condition, List<String> actions) {
        this.name = name;
        this.description = description;
        this.priority = priority;
        this.condition = condition;
        this.actions = actions;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public List<String> getActions() { return actions; }
    public void setActions(List<String> actions) { this.actions = actions; }

    @Override
    public String toString() {
        return "Rule{" +
                "name='" + name + '\'' +
                ", priority=" + priority +
                '}';
    }
}
