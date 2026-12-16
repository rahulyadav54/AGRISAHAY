package com.agrisahay.service;

import com.agrisahay.dto.AuthResponse;
import com.agrisahay.dto.ChangePasswordRequest;
import com.agrisahay.dto.LoginRequest;
import com.agrisahay.dto.RegisterRequest;
import com.agrisahay.entity.User;

public interface AuthService {
    AuthResponse registerFarmer(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    void logout(String authHeader);
    User getCurrentUserInfo();
    void changePassword(ChangePasswordRequest request);
}
