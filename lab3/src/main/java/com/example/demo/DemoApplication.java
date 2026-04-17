
package com.example.demo;

import com.example.demo.model.Transaction;
import com.example.demo.repository.TransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner init(TransactionRepository repo) {
        return args -> {
            if (repo.count() == 0) {

                Transaction t1 = new Transaction();
                t1.setAmount(100);
                t1.setCurrency("USD");
                t1.setStatus("SUCCESS");

                Transaction t2 = new Transaction();
                t2.setAmount(250);
                t2.setCurrency("EUR");
                t2.setStatus("PENDING");

                repo.save(t1);
                repo.save(t2);
            }
        };

    }
}
