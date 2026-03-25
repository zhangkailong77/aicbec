package com.srwasu.module.ozon.controller.admin.login.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-10
 * @Description:
 * @Version: 1.0
 */
@Data
@Schema(description = "登录接口入参")
public class LoginDTO {

    @Schema(description = "手机号码",required = true)
    private String phone;

    @Schema(description = "用户名称",required = true)
    private String nickName;

    @Schema(description = "电子邮箱",required = true)
    private String email;

    @Schema(description = "注册国家")
    private String registereCountry;

    @Schema(description = "统一社会信用码")
    private String creditId;

    @Schema(description = "企业法定名称")
    private String country;

    @Schema(description = "店铺名称")
    private String storeName;

    @Schema(description = "团队ID",required = true)
    private Long storeId;

    @Schema(description = "比赛ID",required = true)
    private Long matchId;
}
