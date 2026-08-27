package com.KeyStone.FieldServiceProject.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "email_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recipientEmail;

    private String subject;

    @Column(length = 5000)
    private String body;

    private LocalDateTime sentAt;

    private boolean sentStatus;

    public EmailLog(
            String recipientEmail,
            String subject,
            String body,
            boolean sentStatus
    ) {
        this.recipientEmail = recipientEmail;
        this.subject = subject;
        this.body = body;
        this.sentStatus = sentStatus;
        this.sentAt = LocalDateTime.now();
    }
}