package com.srwasu.module.race.controller.admin.score.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 竞赛成绩 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ScoreRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2926")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "团队id", example = "25883")
    @ExcelProperty("团队id")
    private Long teamId;

    @Schema(description = "选品方案得分")
    @ExcelProperty("选品方案得分")
    private BigDecimal score;

    @Schema(description = "平台操作得分")
    @ExcelProperty("平台操作得分")
    private BigDecimal mediaScore;

    @Schema(description = "总成绩")
    @ExcelProperty("总成绩")
    private BigDecimal totalScore;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    /**
     * 排名
     */
    @TableField(exist = false)
    @Schema(description = "排名")
    private int ranking;

    /**
     * 几等奖
     */
    @Schema(description = "几等奖")
    @TableField(exist = false)
    private String prize;


}