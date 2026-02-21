package com.bankapp.walletapp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bankapp.walletapp.entity.Account;
import com.bankapp.walletapp.entity.User;
import com.bankapp.walletapp.repository.AccountRepository;
import com.bankapp.walletapp.repository.UserRepository;
import com.bankapp.walletapp.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private AccountRepository accountRepo;

    @Override
    public void createAccount(String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Account account = new Account();
        account.setAccountNumber("ACC" + System.currentTimeMillis());
        account.setBalance(0.0);
        account.setUser(user);

        accountRepo.save(account);
    }
}

