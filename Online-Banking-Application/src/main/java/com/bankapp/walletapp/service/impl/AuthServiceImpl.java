package com.bankapp.walletapp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bankapp.walletapp.dto.LoginRequest;
import com.bankapp.walletapp.dto.RegisterRequest;
import com.bankapp.walletapp.entity.User;
import com.bankapp.walletapp.repository.UserRepository;
import com.bankapp.walletapp.service.AuthService;
import com.bankapp.walletapp.util.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService {

 @Autowired
 private UserRepository userRepo;
 @Autowired
 private PasswordEncoder encoder;
 @Autowired
 private JwtUtil jwtUtil;

 public String register(RegisterRequest request) {
  User user = new User();
  user.setName(request.getName());
  user.setEmail(request.getEmail());
  user.setPassword(encoder.encode(request.getPassword()));
  user.setRole("USER");
  userRepo.save(user);
  return "User Registered Successfully";
 }

 public String login(LoginRequest request) {
  User user = userRepo.findByEmail(request.getEmail())
    .orElseThrow(() -> new RuntimeException("User not found"));

  if(!encoder.matches(request.getPassword(), user.getPassword()))
   throw new RuntimeException("Invalid Credentials");

  return jwtUtil.generateToken(user.getEmail());
 }
}

