package com.example.decision_engine.engine.rules;

import com.example.decision_engine.engine.Rule;
import com.example.decision_engine.model.ApplicationRequest;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class PhoneAreaRule implements Rule {
    private static final Set<Character> ALLOWED = Set.of('0', '2', '5', '8');

    @Override
    public boolean evaluate(ApplicationRequest request) {
        String phone = request.getPhoneNumber();
        return phone != null && !phone.isEmpty() && ALLOWED.contains(phone.charAt(0));
    }
}
