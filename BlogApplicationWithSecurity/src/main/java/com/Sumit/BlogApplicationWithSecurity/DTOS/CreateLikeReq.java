package com.Sumit.BlogApplicationWithSecurity.DTOS;

import com.Sumit.BlogApplicationWithSecurity.Model.Blogs;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateLikeReq {
    @NotNull(message = "Please provide the ID of the post")
    private Long blogId;
}
