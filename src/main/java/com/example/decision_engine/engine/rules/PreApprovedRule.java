package com.example.decision_engine.engine.rules;

import com.example.decision_engine.engine.Rule;
import com.example.decision_engine.model.ApplicationRequest;
import com.example.decision_engine.service.PreApprovedStore;
import org.springframework.stereotype.Component;

@Component
public class PreApprovedRule implements Rule {

    private final PreApprovedStore store;

    public PreApprovedRule(PreApprovedStore store) {
        this.store = store;
    }

    @Override
    public boolean evaluate(ApplicationRequest request) {
        return store.isPreApproved(request.getPhoneNumber());
    }
}
