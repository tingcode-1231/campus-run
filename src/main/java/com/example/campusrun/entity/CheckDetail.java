package com.example.campusrun.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

@Data
@TableName("check_detail")
public class CheckDetail {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer runRecordId;
    private Integer checkpointId;
    private Integer userId;
    private Date checkTime;
    private Double lng;
    private Double lat;
}