package com.Sumit.BlogApplicationWithSecurity.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OTPReq {
    @NotBlank(message = "Please enter your Email")
    @Email(message = "Please enter valid Email address")
    private String email;
    @NotNull(message = "Please enter the OTP")
    private Integer OTP;
}
