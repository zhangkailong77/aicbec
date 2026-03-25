package com.srwasu.module.lazada.controller.admin.login.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - lazada卖家中心登录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class LoginRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8094")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "用户uid", requiredMode = Schema.RequiredMode.REQUIRED, example = "13394")
    @ExcelProperty("用户uid")
    private Long uid;

    @Schema(description = "手机号")
    @ExcelProperty("手机号")
    private Long phone;

    @Schema(description = "密码")
    @ExcelProperty("密码")
    private String password;

    @Schema(description = "竞赛id练习模式没有id", example = "1985")
    @ExcelProperty("竞赛id练习模式没有id")
    private Integer scheduleId;

    @Schema(description = "账户余额")
    @ExcelProperty("账户余额")
    private Integer money;

}