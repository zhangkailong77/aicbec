package com.srwasu.module.lazada.controller.admin.fancoupon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@Schema(description = "店铺粉丝券保存请求 VO")
public class FanCouponSaveReqVO {

    @Schema(description = "id", example = "15753")
    private Long id;

    @Schema(description = "s_id", example = "31892")
    private Long sId;

    @Schema(description = "优惠券名称", example = "新客优惠券")
    private String name;

    @Schema(description = "优惠券使用期限开始时间")
    private LocalDateTime useBeginTime;

    @Schema(description = "优惠券使用期限结束时间")
    private LocalDateTime useEndTime;

    @Schema(description = "优惠券适用范围", example = "1")
    private Integer apply;

    @Schema(description = "最低消费金额", example = "100")
    private Double limitMin;

    @Schema(description = "最高优惠金额", example = "20")
    private Double limitMax;

    @Schema(description = "单笔订单优惠上限", example = "10")
    private Double maxDiscount;

    @Schema(description = "可使用数量", example = "1000")
    private Integer count;

    @Schema(description = "每个买家的最大配额", example = "1")
    private Integer quota;

    @Schema(description = "提早显示优惠券标志", example = "earlyFlag")
    private String earlyFlag;

    @Schema(description = "提早显示日期")
    private LocalDateTime earlyTime;
    @Schema(description = "优惠使用类型")
    private Integer usageType;
}
