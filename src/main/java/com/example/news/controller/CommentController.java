package com.example.news.controller;

import com.example.news.dto.CommentRequestDto;
import com.example.news.dto.CommentResponseDto;
import com.example.news.mapper.CommentMapper;
import com.example.news.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news/{newsId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService service;
    private final CommentMapper mapper;

    @PostMapping
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public CommentResponseDto create(
            @PathVariable Long newsId,
            @Valid @RequestBody CommentRequestDto dto) {

        return mapper.toDto(service.create(newsId, dto));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public List<CommentResponseDto> findAll(@PathVariable Long newsId) {
        return service.findByNews(newsId).stream()
                .map(mapper::toDto)
                .toList();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public CommentResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody CommentRequestDto dto) {

        return mapper.toDto(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}