package com.example.decision_engine.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PreApprovedStore {

    private final Set<String> preApprovedNumbers = ConcurrentHashMap.newKeySet();

    @PostConstruct
    public void loadFromCsv() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("preapproved.csv");
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String phone = line.trim();
                if (!phone.isEmpty()) {
                    preApprovedNumbers.add(phone);
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to load preapproved.csv: " + e.getMessage());
        }
    }

    public boolean isPreApproved(String phone) {
        return preApprovedNumbers.contains(phone);
    }

    public void add(String phone) {
        preApprovedNumbers.add(phone);
    }

    public void remove(String phone) {
        preApprovedNumbers.remove(phone);
    }

    public Set<String> getAll() {
        return Collections.unmodifiableSet(preApprovedNumbers);
    }
}
