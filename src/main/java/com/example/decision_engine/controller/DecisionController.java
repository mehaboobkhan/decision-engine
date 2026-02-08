package com.example.decision_engine.controller;

import com.example.decision_engine.engine.DecisionEngine;
import com.example.decision_engine.model.ApplicationRequest;
import com.example.decision_engine.model.DecisionResponse;
import com.example.decision_engine.validation.RequestValidator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/decision")
public class DecisionController {

    private final DecisionEngine decisionEngine;
    private final RequestValidator validator;

    public DecisionController(DecisionEngine decisionEngine, RequestValidator validator) {
        this.decisionEngine = decisionEngine;
        this.validator = validator;
    }

    @PostMapping
    public ResponseEntity<DecisionResponse> decide(@RequestBody ApplicationRequest request) {
        try {
            validator.validate(request);
            String status = decisionEngine.evaluate(request);
            return ResponseEntity.ok(new DecisionResponse(status));
        } catch (Exception e) {
            return ResponseEntity.ok(new DecisionResponse("declined"));
        }
    }

    @PostMapping("/batch")
    public ResponseEntity<List<DecisionResponse>> decideBatch(
            @RequestBody List<ApplicationRequest> requests) {

        List<DecisionResponse> responses = new ArrayList<>();

        for (ApplicationRequest request : requests) {
            try {
                validator.validate(request);
                String status = decisionEngine.evaluate(request);
                responses.add(new DecisionResponse(status));
            } catch (Exception e) {
                responses.add(new DecisionResponse("declined"));
            }
        }

        return ResponseEntity.ok(responses);
    }
}
