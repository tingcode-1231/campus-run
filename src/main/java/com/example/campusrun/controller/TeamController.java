package com.example.campusrun.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.campusrun.entity.RunRecord;
import com.example.campusrun.entity.Team;
import com.example.campusrun.mapper.RunRecordMapper;
import com.example.campusrun.mapper.TeamMapper;
import com.example.campusrun.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import java.util.Date;

@RestController
@RequestMapping("/team")
public class TeamController {

    @Autowired
    private TeamMapper teamMapper;

    @Autowired
    private RunRecordMapper runRecordMapper;

    @PostMapping("/create")
    public Result create(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return Result.fail("请先登录");

        String code = String.valueOf((int) (Math.random() * 900000 + 100000));
        Team team = new Team();
        team.setCode(code);
        team.setTeamName("队伍_" + code);
        team.setCreatorId(userId);
        team.setMaxNum(4);
        team.setCurrentNum(1);
        team.setMemberIds(userId.toString());
        teamMapper.insert(team);
        return Result.success(team);
    }

    @PostMapping("/join")
    public Result join(String code, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return Result.fail("请先登录");

        Team team = teamMapper.selectOne(new LambdaQueryWrapper<Team>()
                .eq(Team::getCode, code));

        if (team == null) return Result.fail("队伍不存在");
        if (team.getCurrentNum() >= 4) return Result.fail("队伍已满");
        if (team.getCreatorId().equals(userId)) return Result.fail("不能加入自己队伍");
        if (team.getMemberIds().contains(userId.toString())) return Result.fail("已在队伍");

        team.setMemberIds(team.getMemberIds() + "," + userId);
        team.setCurrentNum(team.getCurrentNum() + 1);
        teamMapper.updateById(team);
        return Result.success(team);
    }

    @PostMapping("/startRun")
    public Result startRun(Integer teamId, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        Team team = teamMapper.selectById(teamId);
        if (team == null) return Result.fail("队伍不存在");
        if (!team.getCreatorId().equals(userId)) return Result.fail("仅队长可开始");

        RunRecord r = new RunRecord();
        r.setUserId(userId);
        r.setTeamId(teamId);
        r.setStartTime(new Date());
        r.setStatus("running");
        runRecordMapper.insert(r);
        return Result.success("开始跑步");
    }

    @PostMapping("/finishRun")
    public Result finishRun(Integer teamId, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        Team team = teamMapper.selectById(teamId);
        if (team == null) return Result.fail("队伍不存在");
        if (!team.getCreatorId().equals(userId)) return Result.fail("仅队长可结束");

        LambdaQueryWrapper<RunRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(RunRecord::getTeamId, teamId).eq(RunRecord::getStatus, "running");
        RunRecord r = runRecordMapper.selectOne(wrapper);
        if (r == null) return Result.fail("未在跑步");

        r.setEndTime(new Date());
        r.setStatus("finished");
        runRecordMapper.updateById(r);
        return Result.success("跑步结束");
    }
}