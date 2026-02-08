package com.example.decision_engine.engine;

import com.example.decision_engine.engine.rules.PreApprovedRule;
import com.example.decision_engine.model.ApplicationRequest;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DecisionEngine {

    private final List<Rule> rules;
    private final PreApprovedRule preApprovedRule;

    public DecisionEngine(List<Rule> rules, PreApprovedRule preApprovedRule) {
        this.rules = rules;
        this.preApprovedRule = preApprovedRule;
    }

    public String evaluate(ApplicationRequest request) {
        try {
            if (preApprovedRule.evaluate(request)) {
                return "approved";
            }

            for (Rule rule : rules) {
                if (rule instanceof PreApprovedRule) continue;
                if (!rule.evaluate(request)) {
                    return "declined";
                }
            }
            return "approved";
        } catch (Exception e) {
            return "declined";
        }
    }
}
