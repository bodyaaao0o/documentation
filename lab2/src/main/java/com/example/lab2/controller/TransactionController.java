
package com.example.lab2.controller;

import com.example.lab2.model.Transaction;
import com.example.lab2.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/import")
    public String importCsv() {

        service.importCsv("transactions.csv");

        return "CSV imported";
    }

    @GetMapping
    public List<Transaction> getAll() {

        return service.getAll();

    }

}
