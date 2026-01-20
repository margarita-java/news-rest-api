package com.example.news.mapper;

import com.example.news.dto.UserRequestDto;
import com.example.news.dto.UserResponseDto;
import com.example.news.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(UserRequestDto dto);

    UserResponseDto toDto(User user);
}