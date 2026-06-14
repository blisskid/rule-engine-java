package com.example.ruleengine.loader;

import com.example.ruleengine.model.Rule;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonRuleLoader {
    private final ObjectMapper mapper = new ObjectMapper();

    public List<Rule> loadRules(String filePath) throws IOException {
        return mapper.readValue(new File(filePath), new TypeReference<List<Rule>>() {});
    }
}
