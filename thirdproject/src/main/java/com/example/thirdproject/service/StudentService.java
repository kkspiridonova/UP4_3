package com.example.thirdproject.service;

import com.example.thirdproject.model.StudentModel;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentService {
    List<StudentModel> findAllStudent();
    StudentModel createStudent(StudentModel student);
    StudentModel updateStudent(StudentModel student);
    StudentModel findStudentById(Long id);
    void deleteStudent(Long id);
    Page<StudentModel> getStudents(int page, int size, String search, Long groupId, String sortDir);

}

