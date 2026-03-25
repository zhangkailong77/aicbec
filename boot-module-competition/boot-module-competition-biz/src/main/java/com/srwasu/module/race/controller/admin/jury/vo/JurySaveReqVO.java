package com.srwasu.module.race.controller.admin.jury.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Schema(description = " 竞赛管理后台 - 用户-评委关联信息表	新增/修改 Request VO")
@Data
public class JurySaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6552")
    private Integer id;

    @Schema(description = "评委id", example = "24860")
    private Integer uid;

    @Schema(description = "评委姓名")
    private String nickname;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "公司单位")
    private String company;

    @Schema(description = "职务")
    private String job;

    @Schema(description = "电话")
    private String phone;

    @Schema(description = "所在地")
    private String address;

}