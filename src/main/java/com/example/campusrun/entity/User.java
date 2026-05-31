package com.example.campusrun.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Integer id;

    private String studentId;   // 对应 student_id
    private String username;
    private String password;
    private String avatar;      // 对应 avatar

    private BigDecimal totalKm;      // 对应 total_km
    private Integer totalTimes;      // 对应 total_times
    private Integer totalMinutes;    // 对应 total_minutes

    private LocalDateTime createTime; // 对应 create_time
}