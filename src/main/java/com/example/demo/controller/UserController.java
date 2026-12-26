package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.dao.UserDAO;
import com.example.demo.model.entity.UsersEntity;

import jakarta.validation.Valid;

@Controller
public class UserController {

    private final UserDAO userDAO;

    public UserController(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @GetMapping({ "/", "/index", "/register" })
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new UsersEntity());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") UsersEntity user, BindingResult result) {
        if (result.hasErrors()) {
            return "register"; // Vuelve al formulario con los mensajes de error
        }
        userDAO.addUser(user);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String getUserList(Model model) {
        model.addAttribute("userList", userDAO.getUsers());
        return "userList";
    }

    @GetMapping("/userListByDirection")
    public String userByDirection(@RequestParam(defaultValue = "") String direction, Model model) {
        model.addAttribute("userListByDirection", userDAO.getUsersByDirection(direction));
        model.addAttribute("direction", direction);
        return "userListByDirection";
    }
}
