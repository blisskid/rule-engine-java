package com.example.ruleengine.model;

import java.util.HashMap;
import java.util.Map;

public class Facts {
    private final Map<String, Object> data = new HashMap<>();

    public void put(String key, Object value) {
        data.put(key, value);
    }

    public Object get(String key) {
        return data.get(key);
    }

    public Map<String, Object> asMap() {
        return data;
    }

    @Override
    public String toString() {
        return "Facts{" + "data=" + data + '}';
    }
}
