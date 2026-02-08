package com.example.decision_engine.service;

import com.example.decision_engine.model.ApplicationRequest;
import com.example.decision_engine.risk.Risk;
import org.springframework.stereotype.Component;

@Component
public class RiskService {

    private final Risk risk;
    public RiskService(Risk riskModule) {
        this.risk = riskModule;
    }
    public String getCreditRiskScore(ApplicationRequest request) {
        try {
            return risk.calculateCreditRisk(
                    request.getAge(),
                    request.getNumberOfCreditCards()
            );
        } catch (Exception e) {
            return "HIGH"; // fail-safe → decline
        }
    }
}
