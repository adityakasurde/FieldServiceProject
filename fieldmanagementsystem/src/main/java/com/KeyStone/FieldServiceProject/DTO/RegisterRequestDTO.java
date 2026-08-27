package com.KeyStone.FieldServiceProject.DTO;

import com.KeyStone.FieldServiceProject.ENUM.Role;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDTO {

    private String userName;
    private String userEmail;
    private String password;
    private String phone;
    private Role role;
}