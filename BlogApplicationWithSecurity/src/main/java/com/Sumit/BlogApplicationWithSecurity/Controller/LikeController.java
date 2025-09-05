package com.Sumit.BlogApplicationWithSecurity.Controller;

import com.Sumit.BlogApplicationWithSecurity.DTOS.CreateLikeReq;
import com.Sumit.BlogApplicationWithSecurity.Service.LikeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class LikeController {

    @Autowired
    LikeService service;
    @PostMapping("/like")
    public ResponseEntity<String> likeBlog(@Valid @RequestBody CreateLikeReq req){
        service.createLike(req);
        return ResponseEntity.status(HttpStatus.OK).body("Post liked successfully");
    }

    @DeleteMapping("/unlike/{id}")
    public ResponseEntity<String> unlikeBlog(@PathVariable long id){
        service.unlike(id);
        return ResponseEntity.status(HttpStatus.OK).body("Post unliked");
    }
}
