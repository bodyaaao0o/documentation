
package com.example.lab2.util;

import com.example.lab2.model.Transaction;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public static List<Transaction> read(String path) {

        List<Transaction> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String currency = data[0];
                double amount = Double.parseDouble(data[1]);

                list.add(new Transaction(currency, amount));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
