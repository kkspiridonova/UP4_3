package com.example.thirdproject.service;

import com.example.thirdproject.model.CourseModel;
import java.util.List;
import org.springframework.data.domain.Page;

public interface CourseService {
    Page<CourseModel> getCourses(int page, int size, String search, String sortDir);
    CourseModel createCourse(CourseModel course);
    CourseModel updateCourse(CourseModel course);
    CourseModel findCourseById(Long id);
    void deleteCourse(Long id); // теперь логическое
    List<CourseModel> findAllCourses(); // добавить

}

