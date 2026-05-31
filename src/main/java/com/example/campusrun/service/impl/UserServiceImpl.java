package com.example.campusrun.service.impl;

import com.example.campusrun.entity.User;
import com.example.campusrun.mapper.UserMapper;
import com.example.campusrun.service.UserService;
import com.example.campusrun.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public Result login(String username, String password) {
        if (username == null || password == null) {
            return Result.fail("账号密码不能为空");
        }
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            return Result.fail("用户不存在");
        }
        if (!user.getPassword().equals(password)) {
            return Result.fail("密码错误");
        }
        // 隐藏密码返回给前端
        user.setPassword(null);
        return Result.success(user);
    }

    @Override
    public Result register(User user) {
        // 检查用户名是否已存在
        User exist = userMapper.selectByUsername(user.getUsername());
        if (exist != null) {
            return Result.fail("用户名已存在");
        }
        // 新增用户，其余字段数据库会自动给默认值
        userMapper.insert(user);
        return Result.success("注册成功");
    }
}