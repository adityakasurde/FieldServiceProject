package com.KeyStone.FieldServiceProject.DTO;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailLogDTO {

    private String recipientEmail;
    private String subject;
    private String body;
}