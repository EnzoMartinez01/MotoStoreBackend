package com.store.motostore.service.impl;

import com.store.motostore.Security.JWTService;
import com.store.motostore.dto.LoginDto;
import com.store.motostore.entity.user.Roles;
import com.store.motostore.entity.user.User;
import com.store.motostore.repository.ActiveTokenRepository;
import com.store.motostore.repository.RolesRepository;
import com.store.motostore.repository.UserRepository;
import com.store.motostore.service.IAuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthServiceImpl implements IAuthService {
    private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final UserRepository usersRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final RolesRepository rolesRepository;
    private final EmailService emailService;
    private final ActiveTokenRepository activeTokenRepository;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    public AuthServiceImpl(UserRepository usersRepository,
                                 BCryptPasswordEncoder passwordEncoder,
                                 RolesRepository rolesRepository,
                                 EmailService emailService,
                                 ActiveTokenRepository activeTokenRepository,
                                 AuthenticationManager authenticationManager,
                                 JWTService jwtService) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.rolesRepository = rolesRepository;
        this.emailService = emailService;
        this.activeTokenRepository = activeTokenRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // Register User
    public void registerUser(User users, Integer idRole) {
        try {
            users.setPassword(passwordEncoder.encode(users.getPassword()));

            Roles role = rolesRepository.findById(idRole)
                    .orElseThrow(() -> new RuntimeException("Role not found with id: " + idRole));
            users.setRole(role);

            users.setStatus(true);
            users.setCreatedAt(LocalDateTime.now());

            User savedUsers = usersRepository.save(users);
            logger.info("User " + savedUsers.getEmail() + " created successfully");

            //sendVerificationCode(savedUsers);

        } catch (Exception e) {
            logger.error("Error creando usuario", e);
            throw new RuntimeException("Error creando usuario", e);
        }
    }

    // Send Verification Code
    public void sendVerificationCode(User users) {
        Random random = new Random();
        String code = String.format("%06d", random.nextInt(1000000));
        users.setVerificationCode(code);
        users.setVerificationCodeExpiry(LocalDateTime.now().plusMinutes(2));
        usersRepository.save(users);
        emailService.sendVerificationEmail(users.getEmail(), code, users.getEmail());
    }

    // Re-send verification code
    public boolean resendVerificationCode(String email) {
        Optional<User> userOptional = usersRepository.findByEmail(email);

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            sendVerificationCode(user);
            return true;
        }
        return false;
    }

    // Send Reset Password Verification Code
    public void sendResetPasswordVerificationCode(User users) {
        Random random = new Random();
        String code = String.format("%06d", random.nextInt(1000000));
        users.setVerificationCode(code);
        users.setVerificationCodeExpiry(LocalDateTime.now().plusMinutes(10));
        usersRepository.save(users);
        emailService.sendPasswordResetEmail(users.getEmail(), code, users.getEmail());
    }

    // Re-send password reset email
    public boolean resendPasswordResetVerificationCode(String email) {
        Optional<User> userOptional = usersRepository.findByEmail(email);

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            sendResetPasswordVerificationCode(user);
            return true;
        }
        return false;
    }

    public String changePassword(String code, String newPassword) {
        try {
            User user = usersRepository.findByVerificationCode(code)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Código inválido"));

            if (user.getVerificationCodeExpiry().isBefore(LocalDateTime.now())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Código expirado");
            }

            user.addPasswordToHistory(user.getPassword());
            user.setPassword(passwordEncoder.encode(newPassword));
            user.setVerificationCode(null);
            user.setVerificationCodeExpiry(null);
            usersRepository.save(user);

            return "Contraseña actualizada correctamente.";
        } catch (Exception e) {
            logger.error("Error al cambiar la contraseña", e);
            throw new RuntimeException("Error al cambiar la contraseña", e);
        }
    }

    // Verification Code
    @jakarta.transaction.Transactional
    public boolean verifyUsers(String email, String code) {
        Optional<User> personalOptional = usersRepository.findByEmail(email);

        if (personalOptional.isPresent()) {
            User users = personalOptional.get();
            if (users.getVerificationCodeExpiry().isBefore(LocalDateTime.now())) {
                usersRepository.delete(users);
                return false;
            }
            if (users.getVerificationCode().equals(code) && users.getVerificationCodeExpiry().isAfter(LocalDateTime.now())) {
                users.setStatus(true);
                users.setVerificationCode(null);
                users.setVerificationCodeExpiry(null);
                usersRepository.save(users);
                return true;
            }
        }
        return false;
    }

    // Authentication
    public User authenticate(LoginDto loginDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getEmail(),
                        loginDto.getPassword()
                )
        );

        return usersRepository.findByEmail(loginDto.getEmail()).orElseThrow();
    }

    //Logout
    @Transactional
    public void logout(String token) {
        activeTokenRepository.deleteByToken(token);
        System.out.println("Token eliminado correctamente.");
    }
}
