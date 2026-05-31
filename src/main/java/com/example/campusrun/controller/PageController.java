package com.example.campusrun.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller  // 关键：只用 @Controller，不是 @RestController
public class PageController {

    // 注册页
    @GetMapping("/register")
    public String toRegister() {
        return "register"; // templates/register.html
    }

    // 登录页
    @GetMapping("/login")
    public String toLogin() {
        return "login"; // templates/login.html
    }

    // 主页
    @GetMapping("/home")
    public String toHome() {
        return "home"; // templates/home.html
    }
}