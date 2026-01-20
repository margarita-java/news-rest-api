package com.example.news.mapper;

import com.example.news.dto.CommentResponseDto;
import com.example.news.entity.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CommentMapper {

    @Mapping(target = "author", expression = "java(comment.getAuthor().getUsername())")
    CommentResponseDto toDto(Comment comment);
}

