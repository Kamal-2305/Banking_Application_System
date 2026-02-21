package com.bankapp.walletapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bankapp.walletapp.dto.TransactionResponseDTO;
import com.bankapp.walletapp.dto.TransferRequest;
import com.bankapp.walletapp.service.WalletService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/wallet")
public class WalletController {

 @Autowired
 private WalletService walletService;

 @PostMapping("/add/{accNo}/{amount}")
 public String add(@PathVariable String accNo,@PathVariable Double amount){
  walletService.addMoney(accNo, amount);
  return "Money Added";
 }

 @PostMapping("/transfer")
 public String transfer(@Valid @RequestBody TransferRequest request){
     walletService.transferMoney(request);
     return "Transfer Successful";
 }

 @GetMapping("/history/{accNo}")
 public List<TransactionResponseDTO> history(@PathVariable String accNo){
     return walletService.history(accNo);
 }
}

