package com.srwasu.module.shopee.controller.admin.login.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotNull;


import java.util.*;

@Schema(description = "管理后台 - 卖家中心登录新增/修改 Request VO")
@Data
public class LoginSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14802")
    private Long id;

    @Schema(description = "用户uid", requiredMode = Schema.RequiredMode.REQUIRED, example = "17485")

    private Long uid;
    @Schema(description = "队伍id", requiredMode = Schema.RequiredMode.REQUIRED, example = "17485")

    private Long teamId;

    @Schema(description = "手机号")
    private Long phone;

    @Schema(description = "密码")
    private String password;

    private Integer scheduleId;


    @Schema(description = "金额")
    private Integer money;

}