package com.example.thirdproject.controller;

import com.example.thirdproject.model.TeacherModel;
import com.example.thirdproject.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public String listTeachers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String sort,
            Model model) {

        Sort.Direction direction = sort.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Page<TeacherModel> teachersPage =
                teacherService.findAllTeachers(PageRequest.of(page, size, Sort.by(direction, "lastName")));

        model.addAttribute("teachersPage", teachersPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", teachersPage.getTotalPages());
        model.addAttribute("sortDir", sort);

        return "teachers";
    }

    @GetMapping("/add")
    public String addTeacherForm(Model model) {
        model.addAttribute("teacher", new TeacherModel());
        return "addTeacher";
    }

    @PostMapping("/add")
    public String addTeacher(@Valid @ModelAttribute TeacherModel teacher,
                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "addTeacher";
        }
        teacherService.createTeacher(teacher);
        return "redirect:/teachers";
    }

    @GetMapping("/edit/{id}")
    public String editTeacherForm(@PathVariable Long id, Model model) {
        TeacherModel teacher = teacherService.findTeacherById(id);
        model.addAttribute("teacher", teacher);
        return "editTeacher";
    }

    @PostMapping("/update")
    public String updateTeacher(@Valid @ModelAttribute TeacherModel teacher,
                                BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("teacher", teacher);
            return "editTeacher";
        }
        teacherService.updateTeacher(teacher);
        return "redirect:/teachers";
    }

    @GetMapping("/delete/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
        return "redirect:/teachers";
    }


}
