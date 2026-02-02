package com.example.news.service;

import com.example.news.aop.CheckOwner;
import com.example.news.entity.User;
import com.example.news.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public User create(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Set.of("ROLE_USER"));
        return userRepo.save(user);
    }

    public Page<User> findAll(Pageable pageable) {
        return userRepo.findAll(pageable);
    }

    @CheckOwner(entity = "USER")
    public User findById(Long id) {
        return userRepo.findById(id).orElseThrow();
    }

    @CheckOwner(entity = "USER")
    public User update(Long id, User user) {
        User u = findById(id);
        u.setUsername(user.getUsername());
        return userRepo.save(u);
    }

    @CheckOwner(entity = "USER")
    public void delete(Long id) {
        userRepo.deleteById(id);
    }
}
