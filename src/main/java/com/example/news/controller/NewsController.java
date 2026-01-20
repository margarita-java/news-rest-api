package com.example.news.controller;

import com.example.news.dto.NewsRequestDto;
import com.example.news.dto.NewsResponseDto;
import com.example.news.dto.NewsWithCommentsDto;
import com.example.news.mapper.NewsMapper;
import com.example.news.service.NewsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService service;
    private final NewsMapper mapper;

    @PostMapping
    public ResponseEntity<NewsResponseDto> create(
            @Valid @RequestBody NewsRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.toDto(service.create(dto)));
    }

    @GetMapping
    public Page<NewsResponseDto> findAll(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long authorId,
            Pageable pageable) {

        return service.findAll(categoryId, authorId, pageable)
                .map(mapper::toDto);
    }

    @GetMapping("/{id}")
    public NewsWithCommentsDto findById(@PathVariable Long id) {
        return mapper.toWithCommentsDto(service.findById(id));
    }

    @PutMapping("/{id}")
    public NewsResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody NewsRequestDto dto) {

        return mapper.toDto(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
