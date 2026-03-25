package com.srwasu.module.race.controller.admin.teammenbers.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = " 竞赛管理后台 - 参赛队员团队关联表	 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TeamMenbersRespVO {

    @Schema(description = "团队id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20174")
    @ExcelProperty("团队id")
    private Integer tid;

    @Schema(description = "参赛人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13784")
    @ExcelProperty("参赛人id")
    private Integer uid;
    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;
    @Schema(description = "类型，1是队长，0是队员")
    private Integer type;
    /**
     * 姓名昵称
     */
    @Schema(description = "姓名昵称")
    private String nickname;
    @Schema(description = "班级")
    @ExcelProperty("班级")
    private String classes;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}