package com.blogApplication.service.impl;

import com.blogApplication.dto.CommentDto;
import com.blogApplication.entities.Comment;
import com.blogApplication.entities.Post;
import com.blogApplication.exceptions.ResourceNotFoundException;
import com.blogApplication.mapper.CommentMapper;
import com.blogApplication.repositories.CommentRepository;
import com.blogApplication.repositories.PostRepository;
import com.blogApplication.service.CommentService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private PostRepository postRepository;

    @Override
    public CommentDto createComment(CommentDto commentDto, Integer postId) {

        Post post = this.postRepository.findById(postId)
                .orElseThrow(()->new ResourceNotFoundException("Post", "Id", String.valueOf(postId)));

        Comment comment = CommentMapper.dtoToComment(commentDto);
        comment.setPost(post);
        Comment createdComment = this.commentRepository.save(comment);
        return CommentMapper.commentToDto(createdComment);
    }

    @Override
    public void deleteComment(Integer commentId) {
        Comment comment = this.commentRepository.findById(commentId)
                .orElseThrow(()->new ResourceNotFoundException("Comment", "Id", String.valueOf(commentId)));
        this.commentRepository.delete(comment);
    }
}
