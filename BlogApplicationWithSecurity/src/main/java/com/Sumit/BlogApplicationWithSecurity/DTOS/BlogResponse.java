package com.Sumit.BlogApplicationWithSecurity.DTOS;

import lombok.Data;

import java.util.List;

@Data
public class BlogResponse {
    private long id;
    private String title;
    private String body;
    private UserResponse author;
    private List<LikeResponse> likes;
    private List<CommentResponse> comments;
}
