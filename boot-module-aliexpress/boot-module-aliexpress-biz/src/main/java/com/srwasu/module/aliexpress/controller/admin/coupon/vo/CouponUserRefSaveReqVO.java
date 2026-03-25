package com.srwasu.module.aliexpress.controller.admin.coupon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-优惠券-定向用户关联新增/修改 Request VO")
@Data
public class CouponUserRefSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "744")
    private Long id;

    @Schema(description = "用户id", example = "14408")
    private Long userId;

    @Schema(description = "优惠券id", example = "23076")
    private Long couponId;

    @Schema(description = "创建者姓名", example = "赵六")
    private String createName;

}