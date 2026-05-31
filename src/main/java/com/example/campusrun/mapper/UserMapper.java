package com.example.campusrun.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.campusrun.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    // 按用户名查询，用于登录
    @Select("select * from user where username = #{username}")
    User selectByUsername(String username);
}