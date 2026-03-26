
package com.example.lab2.service;

import com.example.lab2.model.Transaction;
import com.example.lab2.repository.TransactionRepository;
import com.example.lab2.util.CsvReader;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repository;

    public TransactionServiceImpl(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void importCsv(String path) {

        List<Transaction> list = CsvReader.read(path);

        repository.saveAll(list);

    }

    @Override
    public List<Transaction> getAll() {
        return repository.findAll();
    }
}
