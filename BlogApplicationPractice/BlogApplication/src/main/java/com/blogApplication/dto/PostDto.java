package com.blogApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PostDto {

    private int postId;
    private String postTitle;
    private String content;
    private String imageName;
    private Date postDate;

    private CategoryDto categoryDto;
    private UsersDto usersDto;
}
