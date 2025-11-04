package com.bank.controller;

import org.springframework.web.bind.annotation.*;

import com.bank.service.BankingService;

import java.util.Map;

@RestController
@RequestMapping("/api/bank")
public class BankController {

    private final BankingService bankingService;

    public BankController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @PostMapping("/transfer")
    public Map<String,String> transfer(@RequestParam String from,
                                       @RequestParam String to,
                                       @RequestParam double amount) {
        try {
            bankingService.transferMoney(from, to, amount);
            return Map.of("status", "success", "message", "Transfer completed");
        } catch (Exception e) {
            return Map.of("status", "error", "message", e.getMessage());
        }
    }
}
