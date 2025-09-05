package com.Sumit.BlogApplicationWithSecurity.Controller;

import com.Sumit.BlogApplicationWithSecurity.DTOS.LoginReq;
import com.Sumit.BlogApplicationWithSecurity.DTOS.LoginResponse;
import com.Sumit.BlogApplicationWithSecurity.DTOS.OTPReq;
import com.Sumit.BlogApplicationWithSecurity.DTOS.SignUpReq;
import com.Sumit.BlogApplicationWithSecurity.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class AuthController {

    @Autowired
    AuthService service;

    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@Valid @RequestBody SignUpReq req){
        service.signUp(req);
        return ResponseEntity.status(HttpStatus.CREATED).body("Account created Successfully.Please verify your account");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@Valid @RequestBody OTPReq req){
        service.verifyOTP(req);
        return ResponseEntity.status(HttpStatus.OK).body("Account Verified");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody  LoginReq req){
        LoginResponse obj = service.login(req);
        return ResponseEntity.status(HttpStatus.OK).body(obj);
    }
}
