package com.Sumit.BlogApplicationWithSecurity.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginReq {
    @NotBlank(message = "Please enter the email address")
    @Email(message = "Please enter a valid email address")
    private String email;
    @NotBlank(message = "Please enter a password")
    private String password;
}
