package com.example.campusrun.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.campusrun.entity.RunRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RunRecordMapper extends BaseMapper<RunRecord> {
    // 自定义SQL：查询该用户已完成的跑步记录
    @Select("SELECT * FROM run_record WHERE user_id = #{userId} AND status = 'finished'")
    List<RunRecord> findFinishedByUserId(Integer userId);
}