package com.example.campusrun.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.campusrun.entity.User;
import com.example.campusrun.mapper.UserMapper;
import com.example.campusrun.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/user")
public class LoginController {

    @Autowired
    private UserMapper userMapper;

    // 登录：接收 JSON 格式的请求体
    @PostMapping("/login")
    public Result login(@RequestBody User user, HttpSession session) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("student_id", user.getStudentId());
        User dbUser = userMapper.selectOne(wrapper);

        if (dbUser == null) {
            return Result.fail("学号不存在");
        }
        if (!dbUser.getPassword().equals(user.getPassword())) {
            return Result.fail("密码错误");
        }

        session.setAttribute("userId", dbUser.getId());
        return Result.success("登录成功");
    }

    // 注册：接收 JSON 格式的请求体
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        if (user.getStudentId() == null || user.getPassword() == null) {
            return Result.fail("学号和密码不能为空");
        }

        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("student_id", user.getStudentId());
        User exist = userMapper.selectOne(wrapper);

        if (exist != null) {
            return Result.fail("学号已被注册");
        }

        userMapper.insert(user);
        return Result.success("注册成功");
    }
}