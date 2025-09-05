package com.Sumit.BlogApplicationWithSecurity.DTOS;

import com.Sumit.BlogApplicationWithSecurity.Model.Users;
import lombok.Data;

@Data
public class CommentResponse {
    private long id;
    private UserResponse user;
    private String comment;
}
