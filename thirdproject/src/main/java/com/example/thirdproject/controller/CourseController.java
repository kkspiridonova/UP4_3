package com.example.thirdproject.controller;

import com.example.thirdproject.model.CourseModel;
import com.example.thirdproject.service.CourseService;
import com.example.thirdproject.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public String listCourses(
            Model model,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir
    ) {
        Page<CourseModel> coursePage = courseService.getCourses(page, size, search, sortDir);

        model.addAttribute("courses", coursePage.getContent());
        model.addAttribute("teachers", teacherService.findAllActiveTeachers());

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        model.addAttribute("search", search);
        model.addAttribute("sortDir", sortDir);

        return "courses";
    }

    @GetMapping("/add")
    public String addCourseForm(Model model) {
        model.addAttribute("course", new CourseModel());
        model.addAttribute("teachers", teacherService.findAllActiveTeachers());
        return "addCourse";
    }

    @PostMapping("/add")
    public String addCourse(@Valid @ModelAttribute CourseModel course,
                            BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("teachers", teacherService.findAllActiveTeachers());
            return "addCourse";
        }

        if (course.getTeacher() != null && course.getTeacher().getId() != null) {
            course.setTeacher(teacherService.findTeacherById(course.getTeacher().getId()));
        }

        courseService.createCourse(course);
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String editCourseForm(@PathVariable Long id, Model model) {
        CourseModel course = courseService.findCourseById(id);
        model.addAttribute("course", course);
        model.addAttribute("teachers", teacherService.findAllActiveTeachers());
        return "editCourse";
    }

    @PostMapping("/update")
    public String updateCourse(@Valid @ModelAttribute CourseModel course,
                               BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("teachers", teacherService.findAllActiveTeachers());
            model.addAttribute("course", course);
            return "editCourse";
        }

        if (course.getTeacher() != null && course.getTeacher().getId() != null) {
            course.setTeacher(teacherService.findTeacherById(course.getTeacher().getId()));
        }

        courseService.updateCourse(course);
        return "redirect:/courses";
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/courses";
    }
}
