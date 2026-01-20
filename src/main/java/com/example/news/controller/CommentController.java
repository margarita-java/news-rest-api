package com.example.news.controller;

import com.example.news.dto.CommentRequestDto;
import com.example.news.dto.CommentResponseDto;
import com.example.news.mapper.CommentMapper;
import com.example.news.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news/{newsId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService service;
    private final CommentMapper mapper;

    @PostMapping
    public ResponseEntity<CommentResponseDto> create(
            @PathVariable Long newsId,
            @Valid @RequestBody CommentRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.toDto(service.create(newsId, dto)));
    }

    @GetMapping
    public List<CommentResponseDto> findAll(@PathVariable Long newsId) {
        return service.findByNews(newsId).stream()
                .map(mapper::toDto)
                .toList();
    }

    @PutMapping("/{id}")
    public CommentResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody CommentRequestDto dto) {

        return mapper.toDto(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
