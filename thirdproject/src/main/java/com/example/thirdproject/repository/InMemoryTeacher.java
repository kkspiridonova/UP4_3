package com.example.thirdproject.repository;

import com.example.thirdproject.model.TeacherModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Repository
public class InMemoryTeacher {

    private final List<TeacherModel> TEACHERS = new ArrayList<>();

    public List<TeacherModel> findAllTeachers() {
        return TEACHERS;
    }

    public TeacherModel findTeacherById(Long id) {
        return TEACHERS.stream()
                .filter(teacher -> teacher.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public TeacherModel createTeacher(TeacherModel teacher) {
        TEACHERS.add(teacher);
        return teacher;
    }

    public TeacherModel updateTeacher(TeacherModel teacher) {
        var index = IntStream.range(0, TEACHERS.size())
                .filter(i -> TEACHERS.get(i).getId().equals(teacher.getId()))
                .findFirst()
                .orElse(-1);

        if (index == -1) {
            return null;
        }

        TEACHERS.set(index, teacher);
        return teacher;
    }

    public void deleteTeacher(Long id) {
        var teacher = findTeacherById(id);
        if (teacher != null) {
            TEACHERS.remove(teacher);
        }
    }
}
