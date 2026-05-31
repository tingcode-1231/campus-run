package com.example.campusrun.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.util.Date;

@Data
public class Team {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String teamName;
    private String code;       // 邀请码，只用这一个
    private Integer creatorId;
    private Integer maxNum;
    private Integer currentNum;
    private String memberIds;
    private String memberId;
    private String status;
    private Date createTime;
}