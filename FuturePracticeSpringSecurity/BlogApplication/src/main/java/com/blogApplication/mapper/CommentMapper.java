package com.blogApplication.mapper;

import com.blogApplication.dto.CommentDto;
import com.blogApplication.entities.Comment;

public class CommentMapper {

    public static CommentDto commentToDto(Comment comment)
    {
        CommentDto commentDto = new CommentDto();
        commentDto.setContent(comment.getContent());
        return commentDto;
    }

    public static Comment dtoToComment(CommentDto commentDto)
    {
        Comment comment = new Comment();
        comment.setContent(commentDto.getContent());
        return comment;
    }
}
