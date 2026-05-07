package com.example.lab4;

import com.example.lab4.strategy.OutputStrategy;
import com.example.lab4.strategy.StrategySelector;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

@Component
public class DataReader {

    private final StrategySelector selector;

    public DataReader(StrategySelector selector) {
        this.selector = selector;
    }

    public void process() throws Exception {
        OutputStrategy strategy = selector.get();

        URL url = new URL("https://opendata.utah.gov/resource/s9t3-bccv.csv");

        try (BufferedReader reader =
                     new BufferedReader(new InputStreamReader(url.openStream()))) {

            String line;
            while ((line = reader.readLine()) != null) {
                strategy.output(line);
            }
        }
    }
}
