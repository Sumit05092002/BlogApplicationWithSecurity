package com.Sumit.BlogApplicationWithSecurity.Exception;

public class OTPInvalidException extends RuntimeException {
    public OTPInvalidException(String message) {
        super(message);
    }
}
