package com.example.thirdproject.controller;

import com.example.thirdproject.model.GroupModel;
import com.example.thirdproject.service.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/groups")
public class GroupController {

    @Autowired
    private GroupService groupService;

    @GetMapping
    public String getAllGroups(Model model) {
        List<GroupModel> groups = groupService.findAllGroups();
        model.addAttribute("groups", groups);
        model.addAttribute("group", new GroupModel());
        return "groups";
    }


    @GetMapping("/edit/{id}")
    public String editGroup(@PathVariable Long id, Model model) {
        GroupModel group = groupService.findGroupById(id);
        List<GroupModel> groups = groupService.findAllGroups();
        model.addAttribute("groups", groups);
        model.addAttribute("group", group);
        return "groups";
    }

    @PostMapping
    public String saveGroup(@Valid @ModelAttribute("group") GroupModel group,
                            BindingResult bindingResult,
                            Model model) {
        if (bindingResult.hasErrors()) {
            List<GroupModel> groups = groupService.findAllGroups();
            model.addAttribute("groups", groups);
            return "groups";
        }

        if (group.getId() != null) {
            groupService.updateGroup(group);
        } else {
            groupService.createGroup(group);
        }

        return "redirect:/groups";
    }

    @GetMapping("/delete/{id}")
    public String deleteGroup(@PathVariable Long id) {
        groupService.deleteGroup(id);
        return "redirect:/groups";
    }
}