package com.Sumit.BlogApplicationWithSecurity.DTOS;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateCommentReq {
    @NotNull(message = "Please provide the Blog Id")
    private long blogId;
    @NotBlank(message = "Please provide the comment")
    private String comment;
}
