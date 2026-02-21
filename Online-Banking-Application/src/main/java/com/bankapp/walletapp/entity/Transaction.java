package com.bankapp.walletapp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Transaction {

 @Id
 @GeneratedValue
 private Long id;

 private String fromAccount;
 private String toAccount;
 private Double amount;
 private String type;
 private LocalDateTime timestamp;
 public Long getId() {
	return id;
 }
 public void setId(Long id) {
	this.id = id;
 }
 public String getFromAccount() {
	return fromAccount;
 }
 public void setFromAccount(String fromAccount) {
	this.fromAccount = fromAccount;
 }
 public String getToAccount() {
	return toAccount;
 }
 public void setToAccount(String toAccount) {
	this.toAccount = toAccount;
 }
 public Double getAmount() {
	return amount;
 }
 public void setAmount(Double amount) {
	this.amount = amount;
 }
 public String getType() {
	return type;
 }
 public void setType(String type) {
	this.type = type;
 }
 public LocalDateTime getTimestamp() {
	return timestamp;
 }
 public void setTimestamp(LocalDateTime timestamp) {
	this.timestamp = timestamp;
 }
 
}

