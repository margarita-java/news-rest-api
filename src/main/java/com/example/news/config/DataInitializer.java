package com.example.news.config;

import com.example.news.entity.User;
import com.example.news.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initUsers(UserRepository userRepo) {
        return args -> {

            if (userRepo.count() == 0) {

                // ADMIN
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin"));
                admin.setRoles(Set.of("ROLE_ADMIN"));
                userRepo.save(admin);

                // USER
                User user = new User();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user"));
                user.setRoles(Set.of("ROLE_USER"));
                userRepo.save(user);

                // MODERATOR
                User moderator = new User();
                moderator.setUsername("moderator");
                moderator.setPassword(passwordEncoder.encode("moderator"));
                moderator.setRoles(Set.of("ROLE_MODERATOR"));
                userRepo.save(moderator);
            }
        };
    }
}