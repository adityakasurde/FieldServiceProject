package com.KeyStone.FieldServiceProject.DTO;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequestDTO {

    private String userEmail;
    private String password;
}