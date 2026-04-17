
package com.example.lab2.util;

import java.io.FileWriter;
import java.util.Random;

public class CsvGenerator {

    public static void main(String[] args) {

        try {

            FileWriter writer = new FileWriter("transactions.csv");

            Random random = new Random();

            for (int i = 0; i < 1000; i++) {

                double amount = random.nextInt(1000);

                writer.write("USD," + amount + "\n");

            }

            writer.close();

            System.out.println("CSV created");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
