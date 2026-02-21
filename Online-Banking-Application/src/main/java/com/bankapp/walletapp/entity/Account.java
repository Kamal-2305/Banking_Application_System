package com.bankapp.walletapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Account {

 @Id
 @GeneratedValue
 private Long id;

 @Column(unique = true)
 private String accountNumber;

 private Double balance;

 @OneToOne
 @JoinColumn(name = "userss_id")
 private User user;

 public Long getId() {
	return id;
 }

 public void setId(Long id) {
	this.id = id;
 }

 public String getAccountNumber() {
	return accountNumber;
 }

 public void setAccountNumber(String accountNumber) {
	this.accountNumber = accountNumber;
 }

 public Double getBalance() {
	return balance;
 }

 public void setBalance(Double balance) {
	this.balance = balance;
 }

 public User getUser() {
	return user;
 }

 public void setUser(User user) {
	this.user = user;
 }
 
}

