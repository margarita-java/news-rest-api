package com.example.news.service;

import com.example.news.aop.CheckOwner;
import com.example.news.dto.CommentRequestDto;
import com.example.news.entity.Comment;
import com.example.news.repository.CommentRepository;
import com.example.news.repository.NewsRepository;
import com.example.news.repository.UserRepository;
import com.example.news.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository repo;
    private final UserRepository userRepo;
    private final NewsRepository newsRepo;

    public Comment create(Long newsId, CommentRequestDto dto) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails =
                (CustomUserDetails) auth.getPrincipal();

        Comment comment = new Comment();
        comment.setText(dto.getText());
        comment.setAuthor(userDetails.getUser());
        comment.setNews(newsRepo.findById(newsId).orElseThrow());

        return repo.save(comment);
    }

    public List<Comment> findByNews(Long newsId) {
        return repo.findByNewsId(newsId);
    }

    @CheckOwner(entity = "COMMENT")
    public Comment update(Long id, CommentRequestDto dto) {

        Comment c = repo.findById(id).orElseThrow();
        c.setText(dto.getText());
        return repo.save(c);
    }

    @CheckOwner(entity = "COMMENT")
    public void delete(Long id) {
        repo.deleteById(id);
    }
}