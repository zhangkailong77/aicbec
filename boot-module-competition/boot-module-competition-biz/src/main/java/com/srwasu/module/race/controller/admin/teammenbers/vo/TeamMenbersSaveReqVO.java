package com.srwasu.module.race.controller.admin.teammenbers.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;


@Schema(description = " 竞赛管理后台 - 参赛队员团队关联表	新增/修改 Request VO")
@Data
public class TeamMenbersSaveReqVO {

    @Schema(description = "团队id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20174")
    private Integer tid;

    @Schema(description = "参赛人id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13784")
    @NotNull(message = "参赛人id不能为空")
    private Integer uid;
    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;
    /**
     * 姓名昵称
     */
    @Schema(description = "姓名昵称")
    private String nickname;
    @Schema(description = "类型，1是队长，0是队员")
    private Integer type;

    @Schema(description = "班级")
    private String classes;

}