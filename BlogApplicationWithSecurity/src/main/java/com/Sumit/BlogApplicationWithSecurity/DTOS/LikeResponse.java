package com.Sumit.BlogApplicationWithSecurity.DTOS;

import lombok.Data;

@Data
public class LikeResponse {
    private long id;
    private UserResponse user;
}
