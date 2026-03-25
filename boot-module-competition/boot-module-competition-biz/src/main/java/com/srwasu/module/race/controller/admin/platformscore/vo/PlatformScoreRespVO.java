package com.srwasu.module.race.controller.admin.platformscore.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 平台操作得分 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PlatformScoreRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7612")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "平台类型，0是亚马逊,1是速卖通,2是B2B国际站", example = "1")
    @ExcelProperty("平台类型，0是亚马逊,1是速卖通,2是B2B国际站")
    private Integer type;

    @Schema(description = "团队id", example = "29902")
    @ExcelProperty("团队id")
    private Integer teamId;

    @Schema(description = "分数")
    @ExcelProperty("分数")
    private Long grade;
    @Schema(description = "赛程id")
    private Integer scheduleId;

    @Schema(description = "status")
    private Integer status;
    @Schema(description = "得分细节")
    private String gradeDetail;
    @Schema(description = "图片得分")
    private String imgGrade;
    @Schema(description = "详情得分")
    private String detailGrade;
    @Schema(description = "标题得分")
    private String titleGrade;
    @Schema(description = "是否已评分")
    @ExcelProperty("是否已评分")
    private Integer evaluated;


}