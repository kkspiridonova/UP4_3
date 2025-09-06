package com.example.thirdproject.repository;

import com.example.thirdproject.model.CourseModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Repository
public class InMemoryCourse {

    private final List<CourseModel> COURSES = new ArrayList<>();

    public List<CourseModel> findAllCourses() {
        return COURSES;
    }

    public CourseModel findCourseById(Long id) {
        return COURSES.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public CourseModel createCourse(CourseModel course) {
        COURSES.add(course);
        return course;
    }

    public CourseModel updateCourse(CourseModel course) {
        var index = IntStream.range(0, COURSES.size())
                .filter(i -> COURSES.get(i).getId().equals(course.getId()))
                .findFirst()
                .orElse(-1);

        if (index == -1) {
            return null;
        }

        COURSES.set(index, course);
        return course;
    }

    public void deleteCourse(Long id) {
        var course = findCourseById(id);
        if (course != null) {
            COURSES.remove(course);
        }
    }
}
