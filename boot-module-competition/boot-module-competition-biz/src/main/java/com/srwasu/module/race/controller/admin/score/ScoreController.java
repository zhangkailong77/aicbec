package com.srwasu.module.race.controller.admin.score;

import com.srwasu.framework.security.core.LoginUser;
import com.srwasu.framework.security.core.util.SecurityFrameworkUtils;
import org.springframework.web.bind.annotation.*;

import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;


import java.util.*;
import java.io.IOException;

import com.srwasu.framework.common.pojo.PageParam;
import com.srwasu.framework.common.pojo.PageResult;
import com.srwasu.framework.common.pojo.CommonResult;
import com.srwasu.framework.common.util.object.BeanUtils;
import static com.srwasu.framework.common.pojo.CommonResult.success;

import com.srwasu.framework.excel.core.util.ExcelUtils;

import com.srwasu.framework.operatelog.core.annotations.OperateLog;
import static com.srwasu.framework.operatelog.core.enums.OperateTypeEnum.*;

import com.srwasu.module.race.controller.admin.score.vo.*;
import com.srwasu.module.race.dal.dataobject.score.ScoreDO;
import com.srwasu.module.race.service.score.ScoreService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@Tag(name = "管理后台 - 竞赛成绩")
@RestController
@RequestMapping("/race/score")
@Validated
public class ScoreController {

    @Resource
    private ScoreService scoreService;

    @PostMapping("/create")
    @Operation(summary = "创建竞赛成绩")
    @PermitAll
    public CommonResult<Long> createScore(@Valid @RequestBody ScoreSaveReqVO createReqVO) {
        return success(scoreService.createScore(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新竞赛成绩")
    @PermitAll
    public CommonResult<Boolean> updateScore(@Valid @RequestBody ScoreSaveReqVO updateReqVO) {
        scoreService.updateScore(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除竞赛成绩")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteScore(@RequestParam("id") Long id) {
        scoreService.deleteScore(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得竞赛成绩")
    @Parameter(name = "teamId", description = "编号", required = true, example = "1024")
    @Parameter(name = "scheduleId", description = "竞赛id", required = true, example = "1024")
    @PermitAll
    public CommonResult<ScoreRespVO> getScore(@RequestParam("teamId") Long teamId,@RequestParam("scheduleId") Long scheduleId) {
        ScoreDO score = scoreService.getScore(teamId,scheduleId);
        return success(BeanUtils.toBean(score, ScoreRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得竞赛成绩分页")
    @PermitAll
    public CommonResult<PageResult<ScoreRespVO>> getScorePage(@Valid ScorePageReqVO pageReqVO) {

        PageResult<ScoreDO> pageResult = scoreService.getScorePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ScoreRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出竞赛成绩 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportScoreExcel(@Valid ScorePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ScoreDO> list = scoreService.getScorePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "竞赛成绩.xls", "数据", ScoreRespVO.class,
                        BeanUtils.toBean(list, ScoreRespVO.class));
    }



}