package com.Sumit.BlogApplicationWithSecurity.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "likes")
@Data
public class Like {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    @ManyToOne
    private Blogs blog;
    @ManyToOne
    private Users user;
}
