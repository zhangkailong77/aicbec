package com.srwasu.module.race.controller.admin.jury.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.srwasu.module.race.controller.admin.schedules.vo.getGradingProgressListVO;
import com.srwasu.module.race.dal.dataobject.schedules.SchedulesDO;
import com.srwasu.module.race.dal.mysql.schedules.SchedulesMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = " 竞赛管理后台 - 用户-评委关联信息表	 Response VO")
@Data
@ExcelIgnoreUnannotated
public class JuryInfoRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6552")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "评委id", example = "24860")
    @ExcelProperty("评委id")
    private Integer uid;

    @Schema(description = "评委姓名")
    @ExcelProperty("评委姓名")
    private String nickname;

    @Schema(description = "公司单位")
    @ExcelProperty("公司单位")
    private String company;

    @Schema(description = "职务")
    @ExcelProperty("职务")
    private String job;

    @Schema(description = "电话")
    @ExcelProperty("电话")
    private String phone;

    @Schema(description = "所在地")
    @ExcelProperty("所在地")
    private String address;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "竞赛信息", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("竞赛信息")
    private SchedulesDO schedulesDO;

    @Schema(description = "评分进度", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<getGradingProgressListVO> gradingProgress;



}