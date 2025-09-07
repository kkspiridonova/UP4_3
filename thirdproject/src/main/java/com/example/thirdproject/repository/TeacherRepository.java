package com.example.thirdproject.repository;

import com.example.thirdproject.model.TeacherModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeacherRepository extends JpaRepository<TeacherModel, Long> {
    Page<TeacherModel> findAllByDeletedFalse(Pageable pageable);
    List<TeacherModel> findAllByDeletedFalse();

}

