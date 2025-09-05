package com.Sumit.BlogApplicationWithSecurity.Service;

import com.Sumit.BlogApplicationWithSecurity.DTOS.*;
import com.Sumit.BlogApplicationWithSecurity.Exception.BlogNotFoundException;
import com.Sumit.BlogApplicationWithSecurity.Exception.UserNotAuthorizedException;
import com.Sumit.BlogApplicationWithSecurity.Model.*;
import com.Sumit.BlogApplicationWithSecurity.Repository.AuthRepo;
import com.Sumit.BlogApplicationWithSecurity.Repository.BlogsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlogService {

    @Autowired
    BlogsRepo repo;
    @Autowired
    AuthRepo ar;

    public void createBlog(CreateBlogReq req) {
        CustomUserDetails customUserDetails = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Users user = customUserDetails.getUser();

        Blogs blogs = new Blogs();
        blogs.setTitle(req.getTitle());
        blogs.setBody(req.getBody());
        blogs.setAuthor(user);

        repo.save(blogs);

    }

    public List<BlogResponse> fetchBlogs() {
        List<Blogs> response = repo.findAll();
        List<BlogResponse> ans = new ArrayList<>();
        for(Blogs b : response){
            BlogResponse obj = new BlogResponse();
            obj.setId(b.getId());
            obj.setTitle(b.getTitle());
            obj.setBody(b.getBody());

            Users author = b.getAuthor();

            UserResponse ur = new UserResponse();
            ur.setId(author.getId());
            ur.setFirstName(author.getFirstName());
            ur.setLastName(author.getLastName());
            ur.setEmail(author.getEmail());
            obj.setAuthor(ur);

            List< Like> like = b.getLikes();
            List<LikeResponse> likeResponse = new ArrayList<>();
            for(Like l : like){
                LikeResponse lr = new LikeResponse();

                lr.setId(l.getId());
                Users liker = l.getUser();
                UserResponse user = new UserResponse();
                user.setId(liker.getId());
                user.setFirstName(liker.getFirstName());
                user.setLastName(liker.getLastName());
                user.setEmail(liker.getEmail());
                lr.setUser(user);

                likeResponse.add(lr);
            }
            obj.setLikes(likeResponse);

            List<Comment> comment = b.getComments();
            List<CommentResponse> commentResponse = new ArrayList<>();
            for(Comment c : comment){
                CommentResponse cr = new CommentResponse();

                cr.setId(c.getId());
                cr.setComment(c.getComment());
                Users userCommented = c.getUser();

                UserResponse user = new UserResponse();
                user.setId(userCommented.getId());
                user.setFirstName(userCommented.getFirstName());
                user.setLastName(userCommented.getLastName());
                user.setEmail(userCommented.getEmail());

                cr.setUser(user);
                commentResponse.add(cr);
            }

            obj.setComments(commentResponse);

            ans.add(obj);

        }
        return ans;

    }

    public void updateBlogs(UpdateBlogReq req, long id) {
        Blogs blog = repo.findById(id).orElseThrow(()-> new BlogNotFoundException("Blog not found"));
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();
        if(user.getId() == blog.getAuthor().getId()) {
            if (req.getTitle() != null && !req.getTitle().isEmpty()) {
                blog.setTitle(req.getTitle());
            }

            if (req.getBody() != null && !req.getBody().isEmpty()) {
                blog.setBody(req.getBody());
            }

            repo.save(blog);
        }else{
            throw new UserNotAuthorizedException("You are not authorized to update");
        }
    }

    public BlogResponse fetchBlogById(long id) {
        Blogs blog = repo.findById(id).orElseThrow(()->  new BlogNotFoundException("Blog not found"));
        BlogResponse obj = new BlogResponse();
        obj.setId(blog.getId());
        obj.setTitle(blog.getTitle());
        obj.setBody(blog.getBody());


        UserResponse ur = new UserResponse();
        Users user = blog.getAuthor();
        ur.setId(user.getId());
        ur.setFirstName(user.getFirstName());
        ur.setLastName(user.getLastName());
        ur.setEmail(user.getEmail());
        obj.setAuthor(ur);

        List<Like> likes = blog.getLikes();
        List<LikeResponse> likeResponse = new ArrayList<>();
        for(Like l : likes){
            LikeResponse lr = new LikeResponse();
            lr.setId(l.getId());
            UserResponse liker = new UserResponse();
            liker.setId(l.getUser().getId());
            liker.setEmail(l.getUser().getEmail());
            liker.setFirstName(l.getUser().getFirstName());
            liker.setLastName(l.getUser().getLastName());
            lr.setUser(liker);
            likeResponse.add(lr);
        }
        obj.setLikes(likeResponse);

        List<Comment> comments = blog.getComments();
        List<CommentResponse> commentResponse = new ArrayList<>();
        for(Comment c:comments){
            CommentResponse cr = new CommentResponse();
            cr.setId(c.getId());
            cr.setComment(c.getComment());
            UserResponse userres = new UserResponse();
            userres.setId(c.getUser().getId());
            userres.setFirstName(c.getUser().getFirstName());
            userres.setLastName(c.getUser().getLastName());
            userres.setEmail(c.getUser().getEmail());
            cr.setUser(userres);
            commentResponse.add(cr);
        }
        obj.setComments(commentResponse);
        return obj;
    }

    public void deleteBlog(long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) auth.getPrincipal();
        Users user = customUserDetails.getUser();

        Blogs blog = repo.findById(id).orElseThrow(()-> new BlogNotFoundException("Blog not found"));
        if(user.getId() == blog.getAuthor().getId()){
        repo.delete(blog);
        }else{
            throw new UserNotAuthorizedException("You are not authorized to delete this blog");
        }
    }
}
