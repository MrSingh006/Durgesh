package com.blogApplication.service.impl;

import com.blogApplication.config.PostResponse;
import com.blogApplication.dto.PostDto;
import com.blogApplication.entities.Category;
import com.blogApplication.entities.Post;
import com.blogApplication.entities.Users;
import com.blogApplication.exceptions.ResourceNotFoundException;
import com.blogApplication.mapper.PostMapper;
import com.blogApplication.repositories.CategoryRepository;
import com.blogApplication.repositories.PostRepository;
import com.blogApplication.repositories.UserRepository;
import com.blogApplication.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public PostDto createPost(PostDto postDto, int userId,int categoryId) {

        Users user =  this.userRepository.findById(userId)
                .orElseThrow(()->
                        new ResourceNotFoundException("User","Id",String.valueOf(userId)));

        Category category =  this.categoryRepository.findById(categoryId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Category","Id",String.valueOf(categoryId)));

        Post post = PostMapper.dtoToPost(postDto);
        post.setImageName("image.png");
        post.setPostDate(new Date());
        post.setUsers(user);
        post.setCategory(category);
        Post createdPost = this.postRepository.save(post);
        return PostMapper.postToDto(createdPost);
    }

    @Override
    public PostDto getSinglePost(int postId) {
        Post post = this.postRepository.findById(postId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Post","Id",String.valueOf(postId)));
        return PostMapper.postToDto(post);
    }

    @Override
    public PostResponse getAllPosts(int pageNumber,int pageSize,String sortBy,String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")?
                Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNumber,pageSize,sort);
        Page<Post> allPostAfterPagination = this.postRepository.findAll(pageable);
        List<Post> allPosts = allPostAfterPagination.getContent();

        List<PostDto> allPostDto = allPosts.stream()
                .map(PostMapper::postToDto).collect(Collectors.toList());

        PostResponse postResponse = new PostResponse();
        postResponse.setContent(allPostDto);
        postResponse.setPageNumber(allPostAfterPagination.getNumber());
        postResponse.setPageSize(allPostAfterPagination.getSize());
        postResponse.setTotalElements(allPostAfterPagination.getTotalPages());
        postResponse.setLastPage(allPostAfterPagination.isLast());
        return postResponse;
    }

    @Override
    public PostDto updatePost(PostDto postDto, int id) {
        Post post = this.postRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post", "Id", String.valueOf(id)));
        post.setPostTitle(postDto.getPostTitle());
        post.setContent(postDto.getContent());
        post.setImageName(postDto.getImageName());
        Post updatedPost = this.postRepository.save(post);
        return PostMapper.postToDto(updatedPost);
    }

    @Override
    public void deletePost(int id) {
        Post existingPost = this.postRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Post", "Id", String.valueOf(id)));
        this.postRepository.delete(existingPost);
    }

    @Override
    public List<PostDto> getAllPostByCategory(int categoryId) {
        Category category = this.categoryRepository.findById(categoryId).
                orElseThrow(() ->
                        new ResourceNotFoundException("Category", "Id", String.valueOf(categoryId)));
        List<Post> postsByCategory = this.postRepository.findByCategory(category);
        List<PostDto> postDtoList = postsByCategory.stream().map(PostMapper::postToDto).collect(Collectors.toList());
        return postDtoList;
    }

    @Override
    public List<PostDto> getAllPostByUser(int userId) {
        Users user = this.userRepository.findById(userId).
                orElseThrow(() ->
                        new ResourceNotFoundException("Users", "Id", String.valueOf(userId)));
        List<Post> postsByUser = this.postRepository.findByUsers(user);
        List<PostDto> postDtoList = postsByUser.stream().map(PostMapper::postToDto).collect(Collectors.toList());
        return postDtoList;
    }

    @Override
    public List<PostDto> searchPostByKeyword(String keyword) {
        List<Post> byPostTitleContaining = this.postRepository.findByPostTitleContaining(keyword);
        List<PostDto> postDtoList = byPostTitleContaining.stream().map(PostMapper::postToDto).toList();
        return postDtoList;
    }

    @Override
    public List<PostDto> searchPostByCustomQuery(String keyword) {
        List<Post> posts = this.postRepository.searchByCustomQuery(keyword);
        List<PostDto> postDtoList = posts.stream().map(PostMapper::postToDto).toList();
        return postDtoList;
    }
}
