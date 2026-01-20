package com.example.news.mapper;

import com.example.news.dto.NewsResponseDto;
import com.example.news.dto.NewsWithCommentsDto;
import com.example.news.entity.News;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = CommentMapper.class)
public interface NewsMapper {

    @Mapping(target = "author", expression = "java(news.getAuthor().getUsername())")
    @Mapping(target = "category", expression = "java(news.getCategory().getName())")
    @Mapping(target = "commentsCount", expression = "java(news.getComments().size())")
    NewsResponseDto toDto(News news);

    @Mapping(target = "author", expression = "java(news.getAuthor().getUsername())")
    @Mapping(target = "category", expression = "java(news.getCategory().getName())")
    NewsWithCommentsDto toWithCommentsDto(News news);
}