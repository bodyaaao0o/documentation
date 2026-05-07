package com.example.lab4.strategy;

import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

@Component("file")
public class FileOutputStrategy implements OutputStrategy {

    private final BufferedWriter writer;

    public FileOutputStrategy() throws IOException {
        this.writer = new BufferedWriter(new FileWriter("output.txt", true));
    }

    @Override
    public void output(String data) {
        try {
            writer.write(data);
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
