package com.KeyStone.FieldServiceProject.Security;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.KeyStone.FieldServiceProject.DTO.EmailLogDTO;
import com.KeyStone.FieldServiceProject.Entity.EmailLog;
import com.KeyStone.FieldServiceProject.Repository.EmailLogRepository;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailLogService {

    private final JavaMailSender javaMailSender;

    private final EmailLogRepository emailLogRepo;

    public EmailLogService(
            JavaMailSender javaMailSender,
            EmailLogRepository emailLogRepo
    ) {
        this.javaMailSender = javaMailSender;
        this.emailLogRepo = emailLogRepo;
    }

    public String sendResetPasswordEmail(
            String to,
            String token
    ) {

        String resetPasswordLink =
                "http://localhost:6868/reset-password?token="
                        + token;

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(to);

        message.setSubject(
                "Reset your password"
        );

        message.setText(
                "Click the link to reset password:\n"
                        + resetPasswordLink
        );

        javaMailSender.send(message);

        return "Reset password link sent successfully";
    }

    public String notify(EmailLogDTO emailLog) {

        boolean sentStatus = false;

        try {

            MimeMessage message =
                    javaMailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(
                            message,
                            true
                    );

            helper.setTo(
                    emailLog.getRecipientEmail()
            );

            helper.setSubject(
                    emailLog.getSubject()
            );

            helper.setText(
                    emailLog.getBody(),
                    true
            );

            javaMailSender.send(message);

            sentStatus = true;

        } catch (Exception e) {

            sentStatus = false;
        }

        EmailLog log = new EmailLog(
                emailLog.getRecipientEmail(),
                emailLog.getSubject(),
                emailLog.getBody(),
                sentStatus
        );

        emailLogRepo.save(log);

        return sentStatus
                ? "Email sent successfully"
                : "Email sending failed";
    }
}