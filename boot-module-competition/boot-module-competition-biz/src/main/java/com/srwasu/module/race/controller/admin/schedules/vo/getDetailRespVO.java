package com.srwasu.module.race.controller.admin.schedules.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.srwasu.module.race.dal.dataobject.platformscore.PlatformScoreDO;
import com.srwasu.module.race.dal.dataobject.worksgrade.WorksGradeDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = " 竞赛管理后台 - 查看详细分数列表 Response VO")
@Data
@ExcelIgnoreUnannotated
public class getDetailRespVO {

    @Schema(description = "团队id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8532")
    private Integer id;

    @Schema(description = "排名", example = "1")
    private Integer index;

    @Schema(description = "团队名称", example = "芋艿")
    private String name;
    @Schema(description = "分组数量")
    private Integer groupCount;
    @Schema(description = "平台分数列表")
    private List<PlatformScoreDO> platformScoreDOList;

    @Schema(description = "选品分数列表")
    private List<WorksGradeDO> worksGradeDOList;

    @Schema(description = "最终得分平均分", example = "98.5")
    private BigDecimal count3;
    @Schema(description = "评语", example = "这是一个好作品")
    private List<String> comments;
    private String school;
    private String degree;
    private String captainName;
    private String captainPhone;
    private String url;
    private List<String> juryNames;
    private List<String> juryPhones;


}