package com.bank;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.bank.model.Account;
import com.bank.repository.AccountRepository;

@SpringBootApplication
public class BankingSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankingSystemApplication.class, args);
    }

    // Seed some accounts for quick testing
    @Bean
    public CommandLineRunner seedData(AccountRepository accountRepository) {
        return args -> {
            if (accountRepository.count() == 0) {
                Account a1 = new Account(null, "ACC1001", "Alice", 1000.0);
                Account a2 = new Account(null, "ACC1002", "Bob", 500.0);
                accountRepository.save(a1);
                accountRepository.save(a2);
                System.out.println("Seeded sample accounts.");
            }
        };
    }
}
