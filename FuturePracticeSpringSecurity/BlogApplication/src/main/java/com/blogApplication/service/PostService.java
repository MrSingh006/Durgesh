package com.blogApplication.service;

import com.blogApplication.config.PostResponse;
import com.blogApplication.dto.PostDto;

import java.util.List;

public interface PostService {

    PostDto createPost(PostDto postDto,int userId,int CategoryId);
    PostDto getSinglePost(int postId);
    PostResponse getAllPosts(int pageNumber, int pageSize, String sortBy, String sortDir);
    PostDto updatePost(PostDto postDto,int id);
    void deletePost(int id);

    List<PostDto> getAllPostByCategory(int categoryId);
    List<PostDto> getAllPostByUser(int userId);

    List<PostDto> searchPostByKeyword(String keyword);

    List<PostDto> searchPostByCustomQuery(String keyword);
}
