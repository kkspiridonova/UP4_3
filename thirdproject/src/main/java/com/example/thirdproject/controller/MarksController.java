package com.example.thirdproject.controller;

import com.example.thirdproject.model.Marks;
import com.example.thirdproject.service.MarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/marks")
public class MarksController {

    @Autowired
    private MarksService marksService;

    @GetMapping
    public String getAllMarks(Model model) {
        List<Marks> marksList = marksService.findAllMarks();
        model.addAttribute("marksList", marksList);
        model.addAttribute("mark", new Marks());
        return "marks";
    }

    @GetMapping("/edit/{id}")
    public String editMark(@PathVariable Long id, Model model) {
        Marks mark = marksService.findMarksbyId(id);
        List<Marks> marksList = marksService.findAllMarks();
        model.addAttribute("marksList", marksList);
        model.addAttribute("mark", mark);
        return "marks";
    }

    @PostMapping
    public String saveMark(@Valid @ModelAttribute("mark") Marks mark,
                           BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            List<Marks> marksList = marksService.findAllMarks();
            model.addAttribute("marksList", marksList);
            return "marks";
        }

        if (mark.getId() != null) {
            marksService.updateMarks(mark);
        } else {
            marksService.createMarks(mark);
        }

        return "redirect:/marks";
    }

    @GetMapping("/delete/{id}")
    public String deleteMark(@PathVariable Long id) {
        marksService.deleteMarks(id);
        return "redirect:/marks";
    }
}
