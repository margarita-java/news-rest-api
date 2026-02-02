package com.example.news.controller;

import com.example.news.dto.NewsRequestDto;
import com.example.news.dto.NewsResponseDto;
import com.example.news.mapper.NewsMapper;
import com.example.news.service.NewsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService service;
    private final NewsMapper mapper;

    @PostMapping
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public NewsResponseDto create(@Valid @RequestBody NewsRequestDto dto) {
        return mapper.toDto(service.create(dto));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public Page<NewsResponseDto> findAll(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long authorId,
            Pageable pageable) {

        return service.findAll(categoryId, authorId, pageable)
                .map(mapper::toDto);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public NewsResponseDto findById(@PathVariable Long id) {
        return mapper.toDto(service.findById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public NewsResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody NewsRequestDto dto) {

        return mapper.toDto(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','MODERATOR','ADMIN')")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}