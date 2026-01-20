package com.example.news.aop;

import com.example.news.entity.Comment;
import com.example.news.entity.News;
import com.example.news.repository.CommentRepository;
import com.example.news.repository.NewsRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.HandlerMapping;

import java.nio.file.AccessDeniedException;
import java.util.Map;

@Aspect
@Component
@RequiredArgsConstructor
public class OwnershipAspect {

    private final NewsRepository newsRepo;
    private final CommentRepository commentRepo;

    @Before("@annotation(checkOwner)")
    public void check(CheckOwner checkOwner) throws AccessDeniedException {

        ServletRequestAttributes attrs =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attrs.getRequest();

        Map<String, String> pathVars = (Map<String, String>)
                request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);

        Long userId = Long.valueOf(request.getParameter("userId"));
        Long id = Long.valueOf(pathVars.get("id"));

        if (checkOwner.entity().equals("NEWS")) {
            News news = newsRepo.findById(id).orElseThrow();
            if (!news.getAuthor().getId().equals(userId)) {
                throw new AccessDeniedException("You are not the owner of this news");
            }
        }

        if (checkOwner.entity().equals("COMMENT")) {
            Comment comment = commentRepo.findById(id).orElseThrow();
            if (!comment.getAuthor().getId().equals(userId)) {
                throw new AccessDeniedException("You are not the owner of this comment");
            }
        }
    }
}