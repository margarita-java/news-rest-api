package com.example.news.service;

import com.example.news.aop.CheckOwner;
import com.example.news.dto.NewsRequestDto;
import com.example.news.entity.News;
import com.example.news.repository.CategoryRepository;
import com.example.news.repository.NewsRepository;
import com.example.news.repository.UserRepository;
import com.example.news.security.CustomUserDetails;
import com.example.news.specification.NewsSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsRepository newsRepo;
    private final UserRepository userRepo;
    private final CategoryRepository categoryRepo;

    public News create(NewsRequestDto dto) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails userDetails =
                (CustomUserDetails) auth.getPrincipal();

        News news = new News();
        news.setTitle(dto.getTitle());
        news.setContent(dto.getContent());
        news.setAuthor(userDetails.getUser());
        news.setCategory(categoryRepo.findById(dto.getCategoryId()).orElseThrow());

        return newsRepo.save(news);
    }

    public Page<News> findAll(Long categoryId, Long authorId, Pageable pageable) {

        Specification<News> spec = Specification
                .where(NewsSpecification.byCategory(categoryId))
                .and(NewsSpecification.byAuthor(authorId));

        return newsRepo.findAll(spec, pageable);
    }

    public News findById(Long id) {
        return newsRepo.findById(id).orElseThrow();
    }

    @CheckOwner(entity = "NEWS")
    public News update(Long id, NewsRequestDto dto) {

        News news = findById(id);
        news.setTitle(dto.getTitle());
        news.setContent(dto.getContent());

        return newsRepo.save(news);
    }

    @CheckOwner(entity = "NEWS")
    public void delete(Long id) {
        newsRepo.deleteById(id);
    }
}