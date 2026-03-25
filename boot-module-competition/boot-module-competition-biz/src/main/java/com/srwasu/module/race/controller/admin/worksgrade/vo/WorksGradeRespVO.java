package com.srwasu.module.race.controller.admin.worksgrade.vo;

import com.srwasu.module.race.dal.dataobject.works.WorksDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = " 竞赛管理后台 - 作品评分表	 Response VO")
@Data
@ExcelIgnoreUnannotated
public class WorksGradeRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "17327")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "作品id", example = "28292")
    @ExcelProperty("作品id")
    private Integer workId;

    @Schema(description = "作品名", example = "王五")
    @ExcelProperty("作品名")
    private String name;

    @Schema(description = "团队id，团队编号", example = "31430")
    @ExcelProperty("团队id，团队编号")
    private Integer teamId;

    @Schema(description = "团队名", example = "赵六")
    @ExcelProperty("团队名")
    private String teamName;

    @Schema(description = "作品类型，0是文字类型，1是视频类型", example = "2")
    @ExcelProperty("作品类型，0是文字类型，1是视频类型")
    private Integer type;

    @Schema(description = "分数")
    @ExcelProperty("分数")
    private BigDecimal grade;

    @Schema(description = "评委id", example = "27066")
    @ExcelProperty("评委id")
    private Integer juryId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;


    @Schema(description = "url", example = "url")
    private String url;


    @Schema(description = "得分点", example = "得分点")
    private String gradePoint;

    private Integer pdfScore;
    private String comments;


}