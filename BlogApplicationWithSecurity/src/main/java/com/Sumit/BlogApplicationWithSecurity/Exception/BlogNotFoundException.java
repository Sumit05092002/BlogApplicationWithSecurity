package com.Sumit.BlogApplicationWithSecurity.Exception;

public class BlogNotFoundException extends RuntimeException{
    public BlogNotFoundException(String message){
        super(message);
    }
}
