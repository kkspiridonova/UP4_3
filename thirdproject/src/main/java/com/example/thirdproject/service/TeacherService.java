package com.example.thirdproject.service;

import com.example.thirdproject.model.TeacherModel;
import java.util.List;

public interface TeacherService {
    List<TeacherModel> findAllTeachers();
    TeacherModel createTeacher(TeacherModel teacher);
    TeacherModel updateTeacher(TeacherModel teacher);
    TeacherModel findTeacherById(Long id);
    void deleteTeacher(Long id);
}
