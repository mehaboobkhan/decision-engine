package com.example.decision_engine.engine;

import com.example.decision_engine.model.ApplicationRequest;

public interface Rule {
    boolean evaluate(ApplicationRequest request);
}

