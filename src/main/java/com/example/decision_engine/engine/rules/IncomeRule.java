package com.example.decision_engine.engine.rules;

import com.example.decision_engine.engine.Rule;
import com.example.decision_engine.model.ApplicationRequest;
import org.springframework.stereotype.Component;

@Component
public class IncomeRule implements Rule {
    @Override
    public boolean evaluate(ApplicationRequest request) {
        return request.getIncome() > 100_000;
    }
}

