package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class TaskController {
    private static List<TaskItem> taskList = new ArrayList<>();

    static {
        taskList.add(new TaskItem(UUID.randomUUID().toString(),"Làm bài kiểm tra Spring MVC", LocalDate.now().plusDays(2),"HIGH"));
    }

    @GetMapping("/tasks")
    public String showTaskList(Model model) {
        model.addAttribute("task",taskList);
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showTaskForm(Model model) {
        model.addAttribute("taskItem",new TaskItem());
        return "task-form";
    }

    @PostMapping("/tasks")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "task-form";
        }
        taskItem.setId(UUID.randomUUID().toString());
        taskList.add(taskItem);

        return "redirect:/tasks";
    }
}
