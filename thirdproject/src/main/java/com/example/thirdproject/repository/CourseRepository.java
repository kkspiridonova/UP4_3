package com.example.thirdproject.repository;

import com.example.thirdproject.model.CourseModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<CourseModel,Long> {
    Page<CourseModel> findByTitleContainingIgnoreCaseAndDeletedFalse(String title, Pageable pageable);

}
