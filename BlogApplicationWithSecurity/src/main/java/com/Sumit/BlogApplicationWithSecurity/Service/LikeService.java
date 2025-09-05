package com.Sumit.BlogApplicationWithSecurity.Service;

import com.Sumit.BlogApplicationWithSecurity.DTOS.CreateLikeReq;
import com.Sumit.BlogApplicationWithSecurity.Exception.BlogNotFoundException;
import com.Sumit.BlogApplicationWithSecurity.Exception.LikeNotFoundException;
import com.Sumit.BlogApplicationWithSecurity.Exception.UserNotAuthorizedException;
import com.Sumit.BlogApplicationWithSecurity.Model.Blogs;
import com.Sumit.BlogApplicationWithSecurity.Model.CustomUserDetails;
import com.Sumit.BlogApplicationWithSecurity.Model.Like;
import com.Sumit.BlogApplicationWithSecurity.Model.Users;
import com.Sumit.BlogApplicationWithSecurity.Repository.BlogsRepo;
import com.Sumit.BlogApplicationWithSecurity.Repository.LikeRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    @Autowired
    LikeRepo repo;
    @Autowired
    BlogsRepo br;
    public void createLike( CreateLikeReq req) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();

        Blogs blog = br.findById(req.getBlogId()).orElseThrow(()->new BlogNotFoundException("Blog not found"));

        Like like = new Like();
        like.setBlog(blog);
        like.setUser(user);

        repo.save(like);
    }


    public void unlike(long id) {
        Like like = repo.findById(id).orElseThrow(()->new LikeNotFoundException("Post not liked"));
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        if(user.getId() == like.getUser().getId()){
            repo.delete(like);
        }else{
            throw new UserNotAuthorizedException("You are not authorized to unlike");
        }

    }
}
