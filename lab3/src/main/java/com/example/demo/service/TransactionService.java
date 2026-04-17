
package com.example.demo.service;

import com.example.demo.model.Transaction;

import java.util.List;
import java.util.UUID;

public interface TransactionService {
    List<Transaction> getAll();

    Transaction getById(UUID id);

    void save(Transaction t);

    void delete(UUID id);
}
