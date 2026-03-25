package com.srwasu.module.shopee.controller.admin.login.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 卖家中心登录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LoginRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14802")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "用户uid", requiredMode = Schema.RequiredMode.REQUIRED, example = "17485")
    @ExcelProperty("用户uid")
    private Long uid;

    @Schema(description = "手机号")
    @ExcelProperty("手机号")
    private Long phone;

    @Schema(description = "密码")
    @ExcelProperty("密码")
    private String password;

    private Integer money;



}