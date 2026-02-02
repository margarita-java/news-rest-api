package com.example.news.aop;

import com.example.news.entity.Comment;
import com.example.news.entity.News;
import com.example.news.repository.CommentRepository;
import com.example.news.repository.NewsRepository;
import com.example.news.security.CustomUserDetails;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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

        Long id = Long.valueOf(pathVars.get("id"));

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        Long currentUserId = userDetails.getUser().getId();

        boolean isAdminOrModerator =
                authentication.getAuthorities().stream()
                        .anyMatch(a ->
                                a.getAuthority().equals("ROLE_ADMIN")
                                        || a.getAuthority().equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            return;
        }

        if (checkOwner.entity().equals("USER")) {
            if (!id.equals(currentUserId)) {
                throw new AccessDeniedException("You can access only your own profile");
            }
        }

        if (checkOwner.entity().equals("NEWS")) {
            News news = newsRepo.findById(id).orElseThrow();
            if (!news.getAuthor().getId().equals(currentUserId)) {
                throw new AccessDeniedException("You are not the owner of this news");
            }
        }

        if (checkOwner.entity().equals("COMMENT")) {
            Comment comment = commentRepo.findById(id).orElseThrow();
            if (!comment.getAuthor().getId().equals(currentUserId)) {
                throw new AccessDeniedException("You are not the owner of this comment");
            }
        }
    }
}