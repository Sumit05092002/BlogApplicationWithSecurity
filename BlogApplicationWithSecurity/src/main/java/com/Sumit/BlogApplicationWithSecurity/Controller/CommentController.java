package com.Sumit.BlogApplicationWithSecurity.Controller;

import com.Sumit.BlogApplicationWithSecurity.DTOS.CreateCommentReq;
import com.Sumit.BlogApplicationWithSecurity.DTOS.UpdateCommentReq;
import com.Sumit.BlogApplicationWithSecurity.Service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class CommentController {

    @Autowired
    CommentService service;
    @PostMapping("/createComment")
    public ResponseEntity<String> createComment(@Valid @RequestBody CreateCommentReq req){
        service.createComment(req);
        return ResponseEntity.status(HttpStatus.CREATED).body("Comment created successfully");
    }

    @PutMapping("/updateComment/{id}")
    public ResponseEntity<String> updateComment(@Valid @RequestBody UpdateCommentReq req , @PathVariable long id){

        service.updateComment(req,id);
        return ResponseEntity.status(HttpStatus.OK).body("Comment updated successfully");
    }

    @DeleteMapping("/deleteComment/{id}")
    public ResponseEntity<String> deleteComment(@PathVariable long id){
        service.deleteComment(id);
        return ResponseEntity.status(HttpStatus.OK).body("Comment deleted successfully");
    }
}
