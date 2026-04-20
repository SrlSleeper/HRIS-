package com.hrsystem.com.capstone.hris.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrsystem.com.capstone.hris.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
