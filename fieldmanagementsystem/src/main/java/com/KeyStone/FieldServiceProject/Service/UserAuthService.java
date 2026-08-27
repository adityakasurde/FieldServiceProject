package com.KeyStone.FieldServiceProject.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.KeyStone.FieldServiceProject.DTO.AuthResponseDTO;
import com.KeyStone.FieldServiceProject.DTO.LoginRequestDTO;
import com.KeyStone.FieldServiceProject.DTO.RegisterRequestDTO;
import com.KeyStone.FieldServiceProject.Entity.UserAuth;
import com.KeyStone.FieldServiceProject.Repository.UserAuthRepository;
import com.KeyStone.FieldServiceProject.Security.EmailLogService;
import com.KeyStone.FieldServiceProject.Security.JWTUtil;
import com.KeyStone.FieldServiceProject.Security.TokenBlockService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserAuthService {

    private final UserAuthRepository userAuthRepo;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final EmailLogService emailLogService;
    private final TokenBlockService tokenBlockService;

    public UserAuthService(
            UserAuthRepository userAuthRepo,
            JWTUtil jwtUtil,
            PasswordEncoder passwordEncoder,
            EmailLogService emailLogService,
            TokenBlockService tokenBlockService
    ) {
        this.userAuthRepo = userAuthRepo;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.emailLogService = emailLogService;
        this.tokenBlockService = tokenBlockService;
    }

    public String register(
            RegisterRequestDTO register
    ) {

        Optional<UserAuth> existingUser =
                userAuthRepo.findByUserEmail(
                        register.getUserEmail()
                );

        if (existingUser.isPresent()) {

            throw new RuntimeException(
                    "User already exists"
            );
        }

        UserAuth user =
                new UserAuth();

        user.setUserName(
                register.getUserName()
        );

        user.setUserEmail(
                register.getUserEmail()
        );

        user.setPassword(
                passwordEncoder.encode(
                        register.getPassword()
                )
        );

        user.setPhone(
                register.getPhone()
        );

        user.setRole(
                register.getRole()
        );

        userAuthRepo.save(user);

        return "User registered successfully";
    }

    public AuthResponseDTO login(
            LoginRequestDTO login
    ) {

        UserAuth user =
                userAuthRepo
                        .findByUserEmail(
                                login.getUserEmail()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                )
                        );

        if (
                !passwordEncoder.matches(
                        login.getPassword(),
                        user.getPassword()
                )
        ) {

            throw new RuntimeException(
                    "Invalid credentials"
            );
        }

        String token =
                jwtUtil.generateToken(user);

        return new AuthResponseDTO(
                token,
                "Login successful"
        );
    }

    public void forgotPassword(
            String userEmail
    ) {

        UserAuth user =
                userAuthRepo
                        .findByUserEmail(userEmail)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                )
                        );

        String token =
                UUID.randomUUID().toString();

        user.setResetToken(token);

        user.setResetTokenExpiry(
                new Date(
                        System.currentTimeMillis()
                                + 10 * 60 * 1000
                )
        );

        userAuthRepo.save(user);

        emailLogService.sendResetPasswordEmail(
                userEmail,
                token
        );
    }

    public void resetPassword(
            String token,
            String newPassword
    ) {

        UserAuth user =
                userAuthRepo
                        .findByResetToken(token)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Invalid token"
                                )
                        );

        if (
                user.getResetTokenExpiry()
                        .before(new Date())
        ) {

            throw new RuntimeException(
                    "Token expired"
            );
        }

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        user.setResetToken(null);

        user.setResetTokenExpiry(null);

        userAuthRepo.save(user);
    }

    public String logout(
            HttpServletRequest request
    ) {

        String header =
                request.getHeader("Authorization");

        String token =
                jwtUtil.extractToken(header);

        if (token != null) {

            tokenBlockService
                    .blockListToken(token);
        }

        return "Logged out successfully";
    }
}