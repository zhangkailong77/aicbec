package com.srwasu.module.lazada.controller.admin.login.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - lazada卖家中心登录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LoginPageReqVO extends PageParam {

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "用户uid", example = "13394")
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