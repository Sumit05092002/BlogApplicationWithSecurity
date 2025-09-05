package com.Sumit.BlogApplicationWithSecurity.DTOS;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateBlogReq {
    @NotBlank(message = "Please specify the title")
    private String title;
    @NotBlank(message = "Please provide the body of the post")
    private String body;
}
