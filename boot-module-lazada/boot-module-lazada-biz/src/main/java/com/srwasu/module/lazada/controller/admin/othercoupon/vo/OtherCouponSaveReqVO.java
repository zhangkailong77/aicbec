package com.srwasu.module.lazada.controller.admin.othercoupon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Schema(description = "管理后台 - Lazada其他优惠券新增/修改 Request VO")
@Data
public class OtherCouponSaveReqVO {
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15753")
    private Long id;

    @Schema(description = "s_id", example = "31892")
    private Long sId;
    @Schema(description = "活动名称", example = "测试")
    private String name;

    @Schema(description = "优惠券使用期限开始时间", example = "2024-07-15 16:03:07")
    private LocalDateTime useBeginTime;

    @Schema(description = "优惠券使用期限结束时间", example = "2024-07-22 16:03:07")
    private LocalDateTime useEndTime;

    @Schema(description = "提早显示日期", example = "2024-07-15 00:00:00")
    private LocalDateTime earlyTime;

    @Schema(description = "优惠券适用于 1表示全店商品 2表示部分商品", example = "1")
    private Integer apply;

    @Schema(description = "最低消费金额", example = "20")
    private BigDecimal limitMin;

    @Schema(description = "优惠金额", example = "2")
    private BigDecimal limitMax;

    @Schema(description = "单笔订单优惠上限，仅在折扣类型时有值", example = "2")
    private BigDecimal maxDiscount;

    @Schema(description = "优惠券发放总张数", example = "20")
    private Integer count;

    @Schema(description = "单个买家领取张数限制", example = "2")
    private Integer quota;

    @Schema(description = "提早显示优惠券标志", example = "2024-07-15 00:00:00")
    private String earlyFlag;
}
