package com.KeyStone.FieldServiceProject.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.KeyStone.FieldServiceProject.DTO.EmailLogDTO;
import com.KeyStone.FieldServiceProject.Security.EmailLogService;

@RestController
@RequestMapping("/api/email_log")
public class EmailLogController {

    private final EmailLogService emailService;

    public EmailLogController(
            EmailLogService emailService
    ) {
        this.emailService = emailService;
    }

    @PostMapping("/resetPasswordEmail")
    public ResponseEntity<String> sendResetPasswordEmail(
            @RequestParam String to,
            @RequestParam String token
    ) {

        String result =
                emailService.sendResetPasswordEmail(
                        to,
                        token
                );

        return ResponseEntity.ok(result);
    }

    @PostMapping("/notify")
    public ResponseEntity<String> notification(
            @RequestBody EmailLogDTO emailLog
    ) {

        String result =
                emailService.notify(emailLog);

        return ResponseEntity.ok(result);
    }
}