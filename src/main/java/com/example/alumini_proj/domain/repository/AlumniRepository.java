package com.example.alumini_proj.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.alumini_proj.domain.model.Alumni;

public interface AlumniRepository extends JpaRepository<Alumni, Long> {
    List<Alumni> findByUniversityIgnoreCaseAndCurrentRoleIgnoreCase(String university, String currentRole);
}
