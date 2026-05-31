package com.example.campusrun.controller;

import com.example.campusrun.entity.RunRecord;
import com.example.campusrun.mapper.RunRecordMapper;
import com.example.campusrun.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import java.util.Date;

@RestController
@RequestMapping("/run")
public class RunController {

    @Autowired
    private RunRecordMapper runRecordMapper;

    // 开始跑步
    @PostMapping("/start")
    public Result start(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return Result.fail("请先登录");
        }

        RunRecord record = new RunRecord();
        record.setUserId(userId);
        record.setStartTime(new Date());
        record.setStatus("running"); // 加个状态字段更清晰
        runRecordMapper.insert(record);

        // 关键：把新记录的 ID 返回给前端
        return Result.success(record.getId());
    }

    // 结束跑步
    @PostMapping("/finish")
    public Result finish(@RequestBody RunFinishDTO dto, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return Result.fail("请先登录");
        }

        RunRecord record = runRecordMapper.selectById(dto.getRunRecordId());
        if (record == null) {
            return Result.fail("记录不存在");
        }
        if (!record.getUserId().equals(userId)) {
            return Result.fail("不能操作别人的记录");
        }

        record.setEndTime(new Date());
        record.setStatus("finished");
        runRecordMapper.updateById(record);

        return Result.success("跑步结束");
    }

    // 为了接收前端传的 runRecordId，加个简单的 DTO
    public static class RunFinishDTO {
        private Integer runRecordId;
        public Integer getRunRecordId() { return runRecordId; }
        public void setRunRecordId(Integer runRecordId) { this.runRecordId = runRecordId; }
    }
}