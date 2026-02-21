package com.bankapp.walletapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bankapp.walletapp.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	 List<Transaction> findByFromAccountOrToAccount(String from, String to);
	}

