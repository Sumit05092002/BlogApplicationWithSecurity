package com.Sumit.BlogApplicationWithSecurity.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Blogs {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    private String title;
    private String body;
    @ManyToOne
    private Users author;
    @OneToMany(mappedBy = "blog" , cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Like> likes;
    @OneToMany(mappedBy = "blog", cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Comment> comments;
}
