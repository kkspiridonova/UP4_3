package com.example.thirdproject.service;

import com.example.thirdproject.model.TeacherModel;
import com.example.thirdproject.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public List<TeacherModel> findAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public TeacherModel createTeacher(TeacherModel teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public TeacherModel updateTeacher(TeacherModel teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public TeacherModel findTeacherById(Long id) {
        return teacherRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}
