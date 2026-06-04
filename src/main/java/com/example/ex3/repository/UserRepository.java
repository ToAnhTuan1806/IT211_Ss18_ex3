package com.example.ex3.repository;

import com.example.ex3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // 1. Kiểm tra email đã tồn tại chưa khi đăng ký
    boolean existsByEmail(String email);
    // 2. Tìm user theo email khi đăng nhập
    Optional<User> findByEmail(String email);
}
