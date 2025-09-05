package com.Sumit.BlogApplicationWithSecurity.Repository;

import com.Sumit.BlogApplicationWithSecurity.Model.Like;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepo extends JpaRepository<Like,Long> {
}
