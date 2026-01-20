package com.example.news.service;

import com.example.news.entity.Category;
import com.example.news.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repo;

    public Category create(Category c) {
        return repo.save(c);
    }

    public Page<Category> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public Category findById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Category update(Long id, Category c) {
        Category cat = findById(id);
        cat.setName(c.getName());
        return repo.save(cat);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
