package com.example.lab4.strategy;

import org.springframework.stereotype.Component;

@Component("console")
public class ConsoleOutputStrategy implements OutputStrategy {
    @Override
    public void output(String data) {
        System.out.println(data);
    }
}
