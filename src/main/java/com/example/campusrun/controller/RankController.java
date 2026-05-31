package com.example.campusrun.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.campusrun.entity.User;
import com.example.campusrun.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class RankController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/rank/km")
    public List<User> rankByKm() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(User::getTotalKm);
        wrapper.last("limit 10");
        return userMapper.selectList(wrapper);
    }

    @GetMapping("/rank/times")
    public List<User> rankByTimes() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(User::getTotalTimes);
        wrapper.last("limit 10");
        return userMapper.selectList(wrapper);
    }
}