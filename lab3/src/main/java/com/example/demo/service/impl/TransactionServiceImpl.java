
package com.example.demo.service.impl;

import com.example.demo.model.Transaction;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.service.TransactionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repo;

    public TransactionServiceImpl(TransactionRepository repo) {
        this.repo = repo;
    }

    public List<Transaction> getAll() {
        return repo.findAll();
    }

    public Transaction getById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public void save(Transaction t) {
        repo.save(t);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}
