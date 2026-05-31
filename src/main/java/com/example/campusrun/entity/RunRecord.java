package com.example.campusrun.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("run_record")
public class RunRecord {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer teamId;
    private Integer userId;
    private Date startTime;
    private Date endTime;
    private Integer duration;
    private BigDecimal distance;
    private String status;
}