package com.agrisahay.service.impl;

import com.agrisahay.dto.AuthResponse;
import com.agrisahay.dto.ChangePasswordRequest;
import com.agrisahay.dto.LoginRequest;
import com.agrisahay.dto.RegisterRequest;
import com.agrisahay.entity.FarmerProfile;
import com.agrisahay.entity.Role;
import com.agrisahay.entity.User;
import com.agrisahay.exception.BadRequestException;
import com.agrisahay.exception.DuplicateResourceException;
import com.agrisahay.repository.FarmerProfileRepository;
import com.agrisahay.repository.UserRepository;
import com.agrisahay.security.JwtUtil;
import com.agrisahay.security.SecurityUtils;
import com.agrisahay.service.ActivityLogService;
import com.agrisahay.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final FarmerProfileRepository farmerProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final SecurityUtils securityUtils;
    private final ActivityLogService activityLogService;

    public AuthServiceImpl(UserRepository userRepository,
                           FarmerProfileRepository farmerProfileRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager,
                           JwtUtil jwtUtil,
                           SecurityUtils securityUtils,
                           ActivityLogService activityLogService) {
        this.userRepository = userRepository;
        this.farmerProfileRepository = farmerProfileRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.securityUtils = securityUtils;
        this.activityLogService = activityLogService;
    }

    @Override
    @Transactional
    public AuthResponse registerFarmer(RegisterRequest request) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestException("Password and confirm password do not match");
        }
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new DuplicateResourceException("An account with this email already exists");
        }

        User user = new User();
        user.setFullName(request.getFullName().trim());
        user.setEmail(normalizedEmail);
        user.setMobileNumber(request.getMobileNumber().trim());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.FARMER);
        user.setActive(true);
        user = userRepository.save(user);

        FarmerProfile profile = new FarmerProfile();
        profile.setUser(user);
        profile.setState(request.getState().trim());
        profile.setDistrict(request.getDistrict().trim());
        profile.setVillage(request.getVillage().trim());
        profile.setPreferredLanguage(request.getPreferredLanguage() != null ? request.getPreferredLanguage().trim() : "English");
        profile.setProfileCompletionPercent(50);
        farmerProfileRepository.save(profile);

        activityLogService.log(user.getId(), "FARMER_REGISTERED", "New farmer account registered: " + normalizedEmail);

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return new AuthResponse(token, user.getId(), user.getFullName(), user.getEmail(), user.getRole().name());
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, request.getPassword()));
        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        activityLogService.log(user.getId(), "USER_LOGIN", "User logged in: " + user.getRole().name());
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return new AuthResponse(token, user.getId(), user.getFullName(), user.getEmail(), user.getRole().name());
    }

    @Override
    public void logout(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwtUtil.blacklistToken(authHeader.substring(7));
        }
    }

    @Override
    public User getCurrentUserInfo() {
        return securityUtils.getCurrentUser();
    }

    @Override
    @Transactional
    public void changePassword(ChangePasswordRequest request) {
        if (!request.getNewPassword().equals(request.getConfirmNewPassword())) {
            throw new BadRequestException("New password and confirmation do not match");
        }
        User user = securityUtils.getCurrentUser();
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash())) {
            throw new BadRequestException("Current password is incorrect");
        }
        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        activityLogService.log(user.getId(), "PASSWORD_CHANGED", "User changed account password");
    }
}
