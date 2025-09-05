package com.Sumit.BlogApplicationWithSecurity.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SignUpReq {
    @NotBlank(message = "Please enter your Firstname")
    private String firstName;
    @NotBlank(message = "Please enter your Lastname")
    private String lastName;
    @NotBlank(message = "Please enter your Email")
    @Email(message = "Please enter valid Email address")
    private String email;
    @NotBlank(message = "Password is required")
    private String password;
    @NotBlank(message = "Please enter confirm password")
    private String confirmPassword;

}
