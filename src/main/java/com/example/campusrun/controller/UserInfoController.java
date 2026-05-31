package com.example.campusrun.controller;

import com.example.campusrun.entity.User;
import com.example.campusrun.mapper.UserMapper;
import com.example.campusrun.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/user")
public class UserInfoController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/info")
    public Result info(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return Result.fail("未登录");
        }

        User user = userMapper.selectById(userId);
        if (user != null) {
            user.setPassword(null);
        }
        return Result.success(user);
    }
}