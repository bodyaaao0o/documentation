
package com.example.demo.controller;

import com.example.demo.model.Transaction;
import com.example.demo.service.TransactionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("transactions", service.getAll());
        return "transactions";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("transaction", new Transaction());
        return "create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Transaction t) {
        service.save(t);
        return "redirect:/transactions";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable UUID id, Model model) {
        model.addAttribute("transaction", service.getById(id));
        return "edit";
    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute Transaction t) {
        service.save(t);
        return "redirect:/transactions";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable UUID id) {
        service.delete(id);
        return "redirect:/transactions";
    }
}
