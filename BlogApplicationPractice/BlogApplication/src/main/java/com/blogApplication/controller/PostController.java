package com.blogApplication.controller;

import com.blogApplication.config.AppConstants;
import com.blogApplication.config.PostResponse;
import com.blogApplication.dto.PostDto;
import com.blogApplication.dto.ResponseDto;
import com.blogApplication.service.PostService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
@AllArgsConstructor
public class PostController {

    private PostService postService;

    @PostMapping("/user/{userId}/category/{categoryId}")
    public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto,
           @PathVariable("userId") int userId, @PathVariable("categoryId") int categoryId)
    {
        PostDto createdPost = this.postService.createPost(postDto, userId, categoryId);
        return new ResponseEntity<PostDto>(createdPost, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDto> getSinglePost(@PathVariable("id") int postId)
    {
        PostDto singlePost = this.postService.getSinglePost(postId);
        return new ResponseEntity<PostDto>(singlePost, HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<PostResponse> getAllPosts(
            @RequestParam(value = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,
            @RequestParam(value = "pageSize",defaultValue = AppConstants.PAGE_SIZE,required = false) Integer pageSize,
            @RequestParam(value = "sortBy",defaultValue = AppConstants.SORT_BY,required = false) String sortBy,
            @RequestParam(value = "sortDir",defaultValue = AppConstants.SORT_DIR,required = false) String sortDir)
    {
        PostResponse postResponse = this.postService.getAllPosts(pageNumber,pageSize,sortBy,sortDir);
        return new ResponseEntity<PostResponse>(postResponse, HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PostDto> updatePost(@RequestBody PostDto postDto,@PathVariable("id") int postId)
    {
        PostDto updatedPost = this.postService.updatePost(postDto,postId);
        return new ResponseEntity<PostDto>(updatedPost, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> deletePost(@PathVariable("id") int postId)
    {
        this.postService.deletePost(postId);
        return new ResponseEntity<ResponseDto>(new ResponseDto("Post deleted successfully !!"), HttpStatus.OK);
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<List<PostDto>> getAllPostByCategory(@PathVariable("id") int categoryId)
    {
        List<PostDto> allPostByCategory = this.postService.getAllPostByCategory(categoryId);
        return new ResponseEntity<List<PostDto>>(allPostByCategory, HttpStatus.OK);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<PostDto>> getAllPostByUsers(@PathVariable("id") int userId)
    {
        List<PostDto> allPostByUser = this.postService.getAllPostByUser(userId);
        return new ResponseEntity<List<PostDto>>(allPostByUser, HttpStatus.OK);
    }

    @GetMapping("/title/{keyword}")
    public ResponseEntity<List<PostDto>> getAllPostByTitleContaining(@PathVariable("keyword") String keyword)
    {
        List<PostDto> allPostByKeyword = this.postService.searchPostByKeyword(keyword);
        return new ResponseEntity<List<PostDto>>(allPostByKeyword, HttpStatus.OK);
    }

    @GetMapping("/custom/{keyword}")
    public ResponseEntity<List<PostDto>> getAllPostByCustomQuery(@PathVariable("keyword") String keyword)
    {
        List<PostDto> allPostByKeyword = this.postService.searchPostByCustomQuery(keyword);
        return new ResponseEntity<List<PostDto>>(allPostByKeyword, HttpStatus.OK);
    }
}
