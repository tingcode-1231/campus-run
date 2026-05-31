package com.example.campusrun.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.campusrun.entity.CheckDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface CheckDetailMapper extends BaseMapper<CheckDetail> {

    @Select("SELECT COUNT(*) FROM check_detail WHERE run_record_id = #{runRecordId} AND user_id = #{userId}")
    Integer countByRunRecordAndUser(Integer runRecordId, Integer userId);

    @Select("SELECT MAX(checkpoint_id) FROM check_detail WHERE run_record_id = #{runRecordId} AND user_id = #{userId}")
    Integer getMaxCheckpointOrder(Integer runRecordId, Integer userId);
}