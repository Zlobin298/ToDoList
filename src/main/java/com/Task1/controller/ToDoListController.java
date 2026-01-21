package com.Task1.controller;

import com.Task1.model.Authorization;
import com.Task1.service.IToDoList;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class ToDoListController {
    private final IToDoList SERVICE;

    private String lengthPassword;

    @GetMapping("/home")
    protected String get(Model model) {
        try {
            model.addAttribute("lengthPassword", lengthPassword);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "index";
    }

    @PostMapping("save")
    public String saveUser(@RequestParam String email, @RequestParam String password) {
        try {
            Authorization authorization = new Authorization(email, password);
            SERVICE.saveUser(authorization);
        } catch (IllegalArgumentException e) {
            lengthPassword = e.getMessage();
        }

        return "redirect:/home";
    }

}
