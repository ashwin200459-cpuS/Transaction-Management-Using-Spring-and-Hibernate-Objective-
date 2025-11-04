package com.bank.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.model.Account;
import com.bank.model.TransactionRecord;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;

import java.util.Optional;

@Service
public class BankingService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public BankingService(AccountRepository accountRepository,
                          TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public void transferMoney(String fromAcc, String toAcc, double amount) {
        Optional<Account> sOpt = accountRepository.findByAccountNumber(fromAcc);
        Optional<Account> rOpt = accountRepository.findByAccountNumber(toAcc);

        if (!sOpt.isPresent()) {
            throw new IllegalArgumentException("Sender account not found: " + fromAcc);
        }
        if (!rOpt.isPresent()) {
            throw new IllegalArgumentException("Receiver account not found: " + toAcc);
        }

        Account sender = sOpt.get();
        Account receiver = rOpt.get();

        if (sender.getBalance() == null || sender.getBalance() < amount) {
            throw new IllegalStateException("Insufficient balance in account: " + fromAcc);
        }

        // Debit sender
        sender.setBalance(sender.getBalance() - amount);
        accountRepository.save(sender);

        // Simulate a potential runtime issue (uncomment to test rollback)
        // if (amount > 10000) throw new RuntimeException("Simulated failure for large transfers");

        // Credit receiver
        receiver.setBalance(receiver.getBalance() + amount);
        accountRepository.save(receiver);

        // Save transaction record
        TransactionRecord tr = new TransactionRecord(fromAcc, toAcc, amount);
        transactionRepository.save(tr);
    }
}
