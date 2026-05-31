package com.example.campusrun.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.campusrun.entity.Team;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface TeamMapper extends BaseMapper<Team> {

    @Select("SELECT * FROM team WHERE code = #{code} AND status = 'waiting'")
    Team findByCodeAndWaiting(String code);
}