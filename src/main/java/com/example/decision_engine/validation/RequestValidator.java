package com.example.decision_engine.validation;

import com.example.decision_engine.model.ApplicationRequest;
import org.springframework.stereotype.Component;

@Component
public class RequestValidator {
    public void validate(ApplicationRequest request) {
        if (request.getIncome() == null ||
                request.getAge() == null ||
                request.getNumberOfCreditCards() == null ||
                request.getPoliticallyExposed() == null ||
                request.getPhoneNumber() == null) {
            throw new IllegalArgumentException("Missing required fields");
        }
    }
}