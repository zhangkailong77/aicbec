package com.srwasu.module.aliexpress.controller.admin.coupon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-优惠券-定向用户关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CouponUserRefRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "744")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "用户id", example = "14408")
    @ExcelProperty("用户id")
    private Long userId;

    @Schema(description = "优惠券id", example = "23076")
    @ExcelProperty("优惠券id")
    private Long couponId;

    @Schema(description = "创建者姓名", example = "赵六")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}