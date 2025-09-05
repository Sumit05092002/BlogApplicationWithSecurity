package com.Sumit.BlogApplicationWithSecurity.Exception;

public class LikeNotFoundException extends RuntimeException {
    public LikeNotFoundException(String message) {
        super(message);
    }
}
