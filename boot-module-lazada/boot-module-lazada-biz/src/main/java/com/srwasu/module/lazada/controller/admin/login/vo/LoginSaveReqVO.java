package com.srwasu.module.lazada.controller.admin.login.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotNull;
import java.util.*;

import java.util.*;

@Schema(description = "管理后台 - lazada卖家中心登录新增/修改 Request VO")
@Data
public class LoginSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8094")
    private Long id;

    @Schema(description = "用户uid", requiredMode = Schema.RequiredMode.REQUIRED, example = "13394")

    private Long uid;

    @Schema(description = "手机号")
    private Long phone;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "竞赛id练习模式没有id", example = "1985")
    private Integer scheduleId;

    @Schema(description = "账户余额")
    private Integer money;

}