package com.Sumit.BlogApplicationWithSecurity.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Comment {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    private String comment;
    @ManyToOne
    private Blogs blog;
    @ManyToOne
    private Users user;
}
