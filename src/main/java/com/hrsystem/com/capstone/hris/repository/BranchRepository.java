package com.hrsystem.com.capstone.hris.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hrsystem.com.capstone.hris.entity.Branch;

public interface BranchRepository extends JpaRepository<Branch, Long> {
    Optional<Branch> findByCode(String code);
}
