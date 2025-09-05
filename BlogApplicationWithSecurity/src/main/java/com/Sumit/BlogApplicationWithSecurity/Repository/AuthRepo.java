package com.Sumit.BlogApplicationWithSecurity.Repository;

import com.Sumit.BlogApplicationWithSecurity.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthRepo extends JpaRepository<Users,Long> {
    Optional<Users> findByEmail(String email);
}
