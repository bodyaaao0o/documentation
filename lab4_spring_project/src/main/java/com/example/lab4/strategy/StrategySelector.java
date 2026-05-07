package com.example.lab4.strategy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class StrategySelector {

    private final Map<String, OutputStrategy> strategies;
    private final String type;

    public StrategySelector(Map<String, OutputStrategy> strategies,
                            @Value("${output.type:console}") String type) {
        this.strategies = strategies;
        this.type = type.toLowerCase();
    }

    public OutputStrategy get() {
        return strategies.getOrDefault(type, strategies.get("console"));
    }
}
