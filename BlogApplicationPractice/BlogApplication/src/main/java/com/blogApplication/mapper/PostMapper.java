package com.blogApplication.mapper;

import com.blogApplication.dto.PostDto;
import com.blogApplication.entities.Post;

public class PostMapper {

    public static PostDto postToDto(Post post)
    {
        PostDto postDto = new PostDto();
        postDto.setPostTitle(post.getPostTitle());
        postDto.setContent(post.getContent());
        postDto.setImageName(post.getImageName());
        postDto.setPostDate(post.getPostDate());
        postDto.setCategoryDto(CategoryMapper.categoryToDto(post.getCategory()));
        postDto.setUsersDto(UserMapper.userToDto(post.getUsers()));
        return postDto;
    }

    public static Post dtoToPost(PostDto postDto)
    {
        Post post = new Post();
        post.setPostTitle(postDto.getPostTitle());
        post.setContent(postDto.getContent());
        post.setImageName(postDto.getImageName());
        post.setPostDate(postDto.getPostDate());
//        post.setCategory(CategoryMapper.dtoToCategory(postDto.getCategoryDto()));
//        post.setUsers(UserMapper.dtoToUser(postDto.getUsersDto()));
        return post;
    }
}
