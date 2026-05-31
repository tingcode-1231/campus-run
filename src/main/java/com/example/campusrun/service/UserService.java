package com.example.campusrun.service;

import com.example.campusrun.entity.User;
import com.example.campusrun.utils.Result;

public interface UserService {
    Result login(String username, String password);
    Result register(User user);
}