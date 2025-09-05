package com.Sumit.BlogApplicationWithSecurity.Service;

import jakarta.mail.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class OtpService {
    @Autowired
    JavaMailSender jms;

    public void sendOTP(String email, String OTP){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("OTP for Account verification");
        message.setText("OTP for Account activation is " + OTP );
        jms.send(message);
    }
}
