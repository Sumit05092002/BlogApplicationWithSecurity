package com.Sumit.BlogApplicationWithSecurity.Exception;

public class OTPExpiredException extends RuntimeException {
    public OTPExpiredException(String message) {
        super(message);
    }
}
