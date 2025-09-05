package com.Sumit.BlogApplicationWithSecurity.Repository;

import com.Sumit.BlogApplicationWithSecurity.Model.Blogs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogsRepo extends JpaRepository<Blogs,Long> {
}
