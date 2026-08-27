package com.KeyStone.FieldServiceProject.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.KeyStone.FieldServiceProject.DTO.AuthResponseDTO;
import com.KeyStone.FieldServiceProject.DTO.LoginRequestDTO;
import com.KeyStone.FieldServiceProject.DTO.RegisterRequestDTO;
import com.KeyStone.FieldServiceProject.Service.UserAuthService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/user_auth")
public class UserAuthController {

    private final UserAuthService userAuthService;

    public UserAuthController(
            UserAuthService userAuthService
    ) {
        this.userAuthService =
                userAuthService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequestDTO register
    ) {

        return ResponseEntity.ok(
                userAuthService.register(register)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(
            @RequestBody LoginRequestDTO login
    ) {

        return ResponseEntity.ok(
                userAuthService.login(login)
        );
    }

    @PostMapping("/forgotPassword")
    public ResponseEntity<String> forgotPassword(
            @RequestParam String userEmail
    ) {

        userAuthService.forgotPassword(
                userEmail
        );

        return ResponseEntity.ok(
                "Reset mail sent successfully"
        );
    }

    @PostMapping("/resetPassword")
    public ResponseEntity<String> resetPassword(
            @RequestParam String token,
            @RequestParam String newPassword
    ) {

        userAuthService.resetPassword(
                token,
                newPassword
        );

        return ResponseEntity.ok(
                "Password reset successfully"
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            HttpServletRequest request
    ) {

        return ResponseEntity.ok(
                userAuthService.logout(request)
        );
    }
}