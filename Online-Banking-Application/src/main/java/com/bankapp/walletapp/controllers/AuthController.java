package com.bankapp.walletapp.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bankapp.walletapp.dto.LoginRequest;
import com.bankapp.walletapp.dto.RegisterRequest;
import com.bankapp.walletapp.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

 @Autowired
 private AuthService authService;

 @PostMapping("/register")
 public String register(@Valid @RequestBody RegisterRequest request) {
     return authService.register(request);
 }

 @PostMapping("/login")
 public String login(@RequestBody LoginRequest request){
  return authService.login(request);
 }
}

