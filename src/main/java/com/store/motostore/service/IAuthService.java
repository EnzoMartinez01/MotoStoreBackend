package com.store.motostore.service;

import com.store.motostore.dto.LoginDto;
import com.store.motostore.entity.user.User;

public interface IAuthService {
    void registerUser(User user, Integer idRole);
    boolean resendVerificationCode(String email);
    boolean verifyUsers(String email, String code);
    boolean resendPasswordResetVerificationCode(String email);
    String changePassword(String code, String newPassword);
    User authenticate(LoginDto loginDto);
    void logout(String token);
}
