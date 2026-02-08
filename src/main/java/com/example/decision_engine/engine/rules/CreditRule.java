package com.example.decision_engine.engine.rules;

import com.example.decision_engine.engine.Rule;
import com.example.decision_engine.model.ApplicationRequest;
import com.example.decision_engine.service.RiskService;
import org.springframework.stereotype.Component;

@Component
public class CreditRule implements Rule {

    private final RiskService riskService;

    public CreditRule(RiskService riskService) {
        this.riskService = riskService;
    }

    @Override
    public boolean evaluate(ApplicationRequest request) {
        if (request.getNumberOfCreditCards() > 3) return false;

        String risk = riskService.getCreditRiskScore(request);
        return "LOW".equalsIgnoreCase(risk);
    }
}
