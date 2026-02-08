package com.example.decision_engine.model;

public class DecisionResponse {
    private String status;

    public DecisionResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
