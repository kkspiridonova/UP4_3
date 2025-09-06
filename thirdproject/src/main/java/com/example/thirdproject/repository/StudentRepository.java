package com.example.thirdproject.repository;

import com.example.thirdproject.model.GroupModel;
import com.example.thirdproject.model.StudentModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentModel, Long> {
    Page<StudentModel> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<StudentModel> findByGroupAndNameContainingIgnoreCase(GroupModel group, String name, Pageable pageable);
}
