package com.Sumit.BlogApplicationWithSecurity.Service;

import com.Sumit.BlogApplicationWithSecurity.DTOS.CreateCommentReq;
import com.Sumit.BlogApplicationWithSecurity.DTOS.UpdateCommentReq;
import com.Sumit.BlogApplicationWithSecurity.Exception.BlogNotFoundException;
import com.Sumit.BlogApplicationWithSecurity.Exception.CommentNotFoundException;
import com.Sumit.BlogApplicationWithSecurity.Exception.UserNotAuthorizedException;
import com.Sumit.BlogApplicationWithSecurity.Model.Blogs;
import com.Sumit.BlogApplicationWithSecurity.Model.Comment;
import com.Sumit.BlogApplicationWithSecurity.Model.CustomUserDetails;
import com.Sumit.BlogApplicationWithSecurity.Model.Users;
import com.Sumit.BlogApplicationWithSecurity.Repository.BlogsRepo;
import com.Sumit.BlogApplicationWithSecurity.Repository.CommentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    @Autowired
    BlogsRepo br;
    @Autowired
    CommentRepo repo;

    public void createComment(CreateCommentReq req) {
        Blogs blog = br.findById(req.getBlogId()).orElseThrow(()-> new BlogNotFoundException("Blog not found"));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();

        Comment comment = new Comment();
        comment.setBlog(blog);
        comment.setUser(user);
        comment.setComment(req.getComment());

        repo.save(comment);

    }

    public void updateComment(UpdateCommentReq req, long id) {
        Comment comment = repo.findById(id).orElseThrow(()-> new CommentNotFoundException("Comment not found"));
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        if(user.getId() == comment.getUser().getId()){
        if(req.getComment() != null && !req.getComment().isEmpty()){
            comment.setComment(req.getComment());
        }
        repo.save(comment);
        }else{
            throw new UserNotAuthorizedException("You are not authorized to update the comment");
        }
    }


    public void deleteComment(long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();

        Comment comment = repo.findById(id).orElseThrow(()-> new CommentNotFoundException("Comment not found"));
        if(user.getId() == comment.getUser().getId()){
        repo.delete(comment);
        }else{
            throw new UserNotAuthorizedException("You are not authorized to delete the comment");
        }
    }
}
