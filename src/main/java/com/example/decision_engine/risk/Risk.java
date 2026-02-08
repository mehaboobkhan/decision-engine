package com.example.decision_engine.risk;

import org.springframework.stereotype.Component;

@Component
public class Risk {

    public String calculateCreditRisk(int age, int numberOfCreditCards) {
        int sum = age + numberOfCreditCards;
        int mod = sum % 3;

        if (mod == 0) return "LOW";
        if (mod == 1) return "MEDIUM";
        return "HIGH";
    }
}

