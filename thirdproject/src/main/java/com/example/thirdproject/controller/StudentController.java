package com.example.thirdproject.controller;

import com.example.thirdproject.model.CourseModel;
import com.example.thirdproject.model.Marks;
import com.example.thirdproject.model.StudentModel;
import com.example.thirdproject.model.GroupModel;
import com.example.thirdproject.service.MarksService;
import com.example.thirdproject.service.StudentService;
import com.example.thirdproject.service.CourseService;
import com.example.thirdproject.service.GroupService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class StudentController {

    @Qualifier("studentServiceImpl")
    @Autowired
    private StudentService studentService;

    @Autowired
    private MarksService marksService;

    @Autowired
    private GroupService groupService;

    @Autowired
    private CourseService courseService;

    @GetMapping("/students")
    public String getAllStudents(
            Model model,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "search", required = false) String search,
            @RequestParam(value = "groupId", required = false) Long groupId,
            @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir
    ) {
        Page<StudentModel> studentPage = studentService.getStudents(page, size, search, groupId, sortDir);

        model.addAttribute("students", studentPage.getContent());
        model.addAttribute("marks", marksService.findAllMarks());
        model.addAttribute("groups", groupService.findAllGroups());
        model.addAttribute("courses", courseService.findAllCourses());
        model.addAttribute("student", new StudentModel());

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", studentPage.getTotalPages());
        model.addAttribute("search", search);
        model.addAttribute("groupId", groupId);
        model.addAttribute("sortDir", sortDir);

        return "students";
    }


    @PostMapping("/students")
    public String addStudent(@Valid @ModelAttribute StudentModel student,
                             BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("students", studentService.findAllStudent());
            model.addAttribute("marks", marksService.findAllMarks());
            model.addAttribute("groups", groupService.findAllGroups());
            model.addAttribute("courses", courseService.findAllCourses());
            return "students";
        }

        if (student.getMarks() != null && student.getMarks().getId() != null) {
            student.setMarks(marksService.findMarksbyId(student.getMarks().getId()));
        }

        if (student.getGroup() != null && student.getGroup().getId() != null) {
            student.setGroup(groupService.findGroupById(student.getGroup().getId()));
        }

        if (student.getCourses() != null) {
            List<CourseModel> updatedCourses = student.getCourses().stream()
                    .map(c -> courseService.findCourseById(c.getId()))
                    .collect(Collectors.toList());
            student.setCourses(updatedCourses);
        }

        studentService.createStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        StudentModel student = studentService.findStudentById(id);
        model.addAttribute("student", student);
        model.addAttribute("marks", marksService.findAllMarks());
        model.addAttribute("groups", groupService.findAllGroups());
        model.addAttribute("courses", courseService.findAllCourses());
        return "editStudent";
    }

    @PostMapping("/students/update")
    public String updateStudent(@Valid @ModelAttribute StudentModel student,
                                BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("marks", marksService.findAllMarks());
            model.addAttribute("groups", groupService.findAllGroups());
            model.addAttribute("courses", courseService.findAllCourses());
            return "editStudent";
        }

        if (student.getMarks() != null && student.getMarks().getId() != null) {
            student.setMarks(marksService.findMarksbyId(student.getMarks().getId()));
        }

        if (student.getGroup() != null && student.getGroup().getId() != null) {
            student.setGroup(groupService.findGroupById(student.getGroup().getId()));
        }

        if (student.getCourses() != null) {
            List<CourseModel> updatedCourses = student.getCourses().stream()
                    .map(c -> courseService.findCourseById(c.getId()))
                    .collect(Collectors.toList());
            student.setCourses(updatedCourses);
        }

        studentService.updateStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }

}
