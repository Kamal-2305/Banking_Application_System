package com.bankapp.walletapp.service;

import java.util.List;

import com.bankapp.walletapp.dto.TransactionResponseDTO;
import com.bankapp.walletapp.dto.TransferRequest;

public interface WalletService {
	 void addMoney(String accNo, Double amount);
	 void transferMoney(TransferRequest request);
	 public List<TransactionResponseDTO> history(String account);

	}

