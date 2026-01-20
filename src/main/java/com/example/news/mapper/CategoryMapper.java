package com.example.news.mapper;

import com.example.news.dto.CategoryRequestDto;
import com.example.news.dto.CategoryResponseDto;
import com.example.news.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category toEntity(CategoryRequestDto dto);

    CategoryResponseDto toDto(Category category);
}