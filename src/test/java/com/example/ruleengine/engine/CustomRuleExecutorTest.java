package com.example.ruleengine.engine;

import com.example.ruleengine.model.Facts;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomRuleExecutorTest {

    private CustomRuleExecutor executor;
    private Facts facts;

    @BeforeEach
    public void setup() {
        executor = new CustomRuleExecutor();
        facts = new Facts();
    }

    @Test
    public void testBasicArithmetic() {
        facts.put("a", 10);
        facts.put("b", 20);
        assertTrue(executor.evaluate("a + b == 30", facts));
        assertTrue(executor.evaluate("b - a == 10", facts));
        assertTrue(executor.evaluate("a * 2 == 20", facts));
        assertTrue(executor.evaluate("b / 2 == 10", facts));
    }

    @Test
    public void testPrecedenceAndParentheses() {
        assertTrue(executor.evaluate("1 + 2 * 3 == 7", facts));
        assertTrue(executor.evaluate("(1 + 2) * 3 == 9", facts));
        assertTrue(executor.evaluate("10 - 2 + 3 == 11", facts)); // Left associative
        assertTrue(executor.evaluate("10 - (2 + 3) == 5", facts));
    }

    @Test
    public void testComparisons() {
        facts.put("total", 1500);
        assertTrue(executor.evaluate("total > 1000", facts));
        assertTrue(executor.evaluate("total >= 1500", facts));
        assertFalse(executor.evaluate("total < 1000", facts));
        assertTrue(executor.evaluate("total <= 1500", facts));
        assertTrue(executor.evaluate("total != 0", facts));
    }

    @Test
    public void testStringComparisons() {
        facts.put("status", "NEW");
        assertTrue(executor.evaluate("status == 'NEW'", facts));
        assertFalse(executor.evaluate("status == 'OLD'", facts));
    }

    @Test
    public void testAssignments() {
        executor.execute("x = 10 * 5", facts);
        assertEquals(50.0, facts.get("x"));
        
        executor.execute("status = 'PRIORITY'", facts);
        assertEquals("PRIORITY", facts.get("status"));
    }

    @Test
    public void testComplexExpression() {
        facts.put("orderTotal", 2000);
        facts.put("discountRate", 0.1);
        assertTrue(executor.evaluate("(orderTotal * discountRate) > 150", facts));
        assertFalse(executor.evaluate("(orderTotal * discountRate) > 250", facts));
    }
}
