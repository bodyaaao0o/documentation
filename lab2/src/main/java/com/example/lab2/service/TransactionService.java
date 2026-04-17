
package com.example.lab2.service;

import com.example.lab2.model.Transaction;

import java.util.List;

public interface TransactionService {

    void importCsv(String path);

    List<Transaction> getAll();

}
