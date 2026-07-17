package com.demo.upimesh.config;

import com.demo.upimesh.model.Account;
import com.demo.upimesh.model.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private AccountRepository accountRepo;

    @Override
    public void run(String... args) throws Exception {
        if (accountRepo.count() == 0) {
            Account alice = new Account("alice@demo", "Alice", new BigDecimal("5000.00"));
            Account bob = new Account("bob@demo", "Bob", new BigDecimal("1000.00"));
            Account carol = new Account("carol@demo", "Carol", new BigDecimal("2500.00"));
            Account dave = new Account("dave@demo", "Dave", new BigDecimal("500.00"));

            accountRepo.saveAll(List.of(alice, bob, carol, dave));
            System.out.println(">> MySQL Database seeded with initial balances!");
        }
    }
}