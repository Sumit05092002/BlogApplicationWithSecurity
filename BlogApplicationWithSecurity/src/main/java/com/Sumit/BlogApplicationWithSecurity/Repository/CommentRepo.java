package com.Sumit.BlogApplicationWithSecurity.Repository;

import com.Sumit.BlogApplicationWithSecurity.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepo extends JpaRepository<Comment,Long> {
}
