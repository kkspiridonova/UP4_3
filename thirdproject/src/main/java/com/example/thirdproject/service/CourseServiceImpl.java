package com.example.thirdproject.service;

import com.example.thirdproject.model.CourseModel;
import com.example.thirdproject.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }


    @Override
    public CourseModel createCourse(CourseModel course) {
        return courseRepository.save(course);
    }

    @Override
    public CourseModel updateCourse(CourseModel course) {
        return courseRepository.save(course);
    }

    @Override
    public CourseModel findCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteCourse(Long id) {
        CourseModel course = findCourseById(id);
        if (course != null) {
            course.setDeleted(true);
            courseRepository.save(course);
        }}
    @Override
    public Page<CourseModel> getCourses(int page, int size, String search, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by("duration").descending() : Sort.by("duration").ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        if (search == null) search = "";
        return courseRepository.findByTitleContainingIgnoreCaseAndDeletedFalse(search, pageable);
    }
    @Override
    public List<CourseModel> findAllCourses() {
        return courseRepository.findAll().stream()
                .filter(c -> Boolean.FALSE.equals(c.getDeleted()))
                .collect(Collectors.toList());
    }

}
