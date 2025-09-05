package com.Sumit.BlogApplicationWithSecurity.Controller;

import com.Sumit.BlogApplicationWithSecurity.DTOS.BlogResponse;
import com.Sumit.BlogApplicationWithSecurity.DTOS.CreateBlogReq;
import com.Sumit.BlogApplicationWithSecurity.DTOS.UpdateBlogReq;
import com.Sumit.BlogApplicationWithSecurity.Model.CustomUserDetails;
import com.Sumit.BlogApplicationWithSecurity.Service.BlogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class BlogsController {
    @Autowired
    BlogService service;


    @PostMapping("/createBlogs")
    public ResponseEntity<String> createBlogs(@Valid @RequestBody CreateBlogReq req){
        service.createBlog(req);
        return ResponseEntity.status(HttpStatus.CREATED).body("Blog Created Successfully");
    }

    @GetMapping("/getBlogs")
    public ResponseEntity<List<BlogResponse>> fetchBlogs(){
        List<BlogResponse> response = service.fetchBlogs();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/updateBlogs/{id}")
    public ResponseEntity<String> updateBlogs(@RequestBody UpdateBlogReq req , @PathVariable long id){
        service.updateBlogs(req,id);
        return ResponseEntity.status(HttpStatus.OK).body("Blog updated successfully");
    }

    @PostMapping("/fetchBlogById/{id}")
    public ResponseEntity<BlogResponse> fetchBlogById(@PathVariable long id){
        BlogResponse obj = service.fetchBlogById(id);
        return ResponseEntity.status(HttpStatus.OK).body(obj);
    }

    @DeleteMapping("/deleteBlog/{id}")
    public ResponseEntity<String> deleteBlog(@PathVariable long id){
        service.deleteBlog(id);
        return ResponseEntity.status(HttpStatus.OK).body("Blog Deleted successfully");
    }
}
