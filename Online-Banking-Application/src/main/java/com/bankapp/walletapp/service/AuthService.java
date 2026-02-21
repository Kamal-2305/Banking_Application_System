package com.bankapp.walletapp.service;

import com.bankapp.walletapp.dto.LoginRequest;
import com.bankapp.walletapp.dto.RegisterRequest;

public interface AuthService {
	 String register(RegisterRequest request);
	 String login(LoginRequest request);
	}

