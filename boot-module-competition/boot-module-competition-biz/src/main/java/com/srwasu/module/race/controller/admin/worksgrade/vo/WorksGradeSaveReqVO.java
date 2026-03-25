package com.srwasu.module.race.controller.admin.worksgrade.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
 
import java.math.BigDecimal;

@Schema(description = " 竞赛管理后台 - 作品评分表	新增/修改 Request VO")
@Data
public class WorksGradeSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "17327")
    private Integer id;

    @Schema(description = "作品id", example = "28292")
    private Integer workId;

    @Schema(description = "作品名", example = "王五")
    private String name;

    @Schema(description = "团队id，团队编号", example = "31430")
    private Integer teamId;

    @Schema(description = "团队名", example = "赵六")
    private String teamName;

    @Schema(description = "作品类型，0是文字类型，1是视频类型", example = "2")
    private Integer type;

    @Schema(description = "分数")
    private BigDecimal grade;

    @Schema(description = "评委id", example = "27066")
    private Integer juryId;


    @Schema(description = "url", example = "url")
    private String url;

    @Schema(description = "得分点", example = "得分点")
    private String gradePoint;

    private Integer pdfScore;
    private String comments;



}