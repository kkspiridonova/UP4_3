package com.example.thirdproject.service;

import com.example.thirdproject.model.TeacherModel;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TeacherService {
    Page<TeacherModel> findAllTeachers(Pageable pageable);
    TeacherModel createTeacher(TeacherModel teacher);
    TeacherModel updateTeacher(TeacherModel teacher);
    TeacherModel findTeacherById(Long id);
    void deleteTeacher(Long id);
    List<TeacherModel> findAllActiveTeachers(); // для курсов (выпадающий список, только активные)

}
