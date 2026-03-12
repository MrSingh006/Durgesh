package com.blogApplication.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ManyToAny;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "post")
public class Post extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="postId")
    private int postId;

    @Column(name ="postTitle")
    private String postTitle;

    @Column(name ="content")
    private String content;

    @Column(name ="imageName")
    private String imageName;

    @Column(name ="postDate")
    private Date postDate;

    @ManyToOne
    @JoinColumn(name = "Category_Id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "User_Id")
    private Users users;

    @OneToMany(mappedBy = "post",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private Set<Comment> comments = new HashSet<>();
}
