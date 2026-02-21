package com.bankapp.walletapp.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bankapp.walletapp.dto.TransactionResponseDTO;
import com.bankapp.walletapp.dto.TransferRequest;
import com.bankapp.walletapp.entity.Account;
import com.bankapp.walletapp.entity.Transaction;
import com.bankapp.walletapp.exception.AccountNotFoundException;
import com.bankapp.walletapp.exception.InsufficientBalanceException;
import com.bankapp.walletapp.repository.AccountRepository;
import com.bankapp.walletapp.repository.TransactionRepository;
import com.bankapp.walletapp.service.WalletService;

import jakarta.transaction.Transactional;

@Service
public class WalletServiceImpl implements WalletService {

 @Autowired
 private AccountRepository accRepo;
 @Autowired
 private TransactionRepository txRepo;

 @Transactional
 public void addMoney(String accNo, Double amount) {
  Account acc = accRepo.findByAccountNumber(accNo).orElseThrow();
  acc.setBalance(acc.getBalance() + amount);

  Transaction tx = new Transaction();
  tx.setToAccount(accNo);
  tx.setAmount(amount);
  tx.setType("CREDIT");
  tx.setTimestamp(LocalDateTime.now());

  txRepo.save(tx);
 }

 @Transactional
 public void transferMoney(TransferRequest request) {
	 Account from = accRepo.findByAccountNumber(request.getFromAccount())
		        .orElseThrow(() ->
		                new AccountNotFoundException("From account not found"));

		Account to = accRepo.findByAccountNumber(request.getToAccount())
		        .orElseThrow(() ->
		                new AccountNotFoundException("To account not found"));


  if (from.getBalance() < request.getAmount()) {
	    throw new InsufficientBalanceException(
	            "Insufficient balance in account " + from.getAccountNumber()
	    );
	}



  from.setBalance(from.getBalance() - request.getAmount());
  to.setBalance(to.getBalance() + request.getAmount());

  Transaction tx = new Transaction();
  tx.setFromAccount(from.getAccountNumber());
  tx.setToAccount(to.getAccountNumber());
  tx.setAmount(request.getAmount());
  tx.setType("TRANSFER");
  tx.setTimestamp(LocalDateTime.now());

  txRepo.save(tx);
 }
 
 private TransactionResponseDTO mapToDTO(Transaction tx) {

	    TransactionResponseDTO dto = new TransactionResponseDTO();

	    dto.setAmount(tx.getAmount());
	    dto.setType(tx.getType());
	    dto.setFromAccount(tx.getFromAccount());
	    dto.setToAccount(tx.getToAccount());
	    dto.setTimestamp(tx.getTimestamp());

	    return dto;
	}


 public List<TransactionResponseDTO> history(String accNo) {

	    List<Transaction> transactions =
	            txRepo.findByFromAccountOrToAccount(accNo, accNo);

	    return transactions.stream()
	            .map(this::mapToDTO)
	            .toList();
	}

}

