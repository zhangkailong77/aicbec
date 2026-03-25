package com.srwasu.module.lazada.controller.admin.freeshipping.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@Schema(description = "创建/更新lazada包邮活动请求 VO")
public class FreeShippingSaveReqVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "店铺ID", example = "114")
    private Long sId;

    @Schema(description = "活动名称", required = true, example = "测试活动")
    @NotNull(message = "活动名称不能为空")
    private String name;

    @Schema(description = "活动时间类型，1=长期有效，2=特定时间段有效", required = true, example = "1")
    @NotNull(message = "活动时间类型不能为空")
    private Integer validityType;

    @Schema(description = "活动开始时间", example = "2024-07-17T08:49:59")
    private LocalDateTime useBeginTime;

    @Schema(description = "活动结束时间", example = "2025-07-17T08:49:59")
    private LocalDateTime useEndTime;

    @Schema(description = "活动预算类型，1=无预算上限，2=有限预算", required = true, example = "1")
    @NotNull(message = "活动预算类型不能为空")
    private Integer budgetType;

    @Schema(description = "预算金额", example = "1000.00")
    private Double budgetAmount;

    @Schema(description = "补贴类型，1=全部包邮，2=部分包邮", required = true, example = "1")
    @NotNull(message = "补贴类型不能为空")
    private Integer subsidyType;

    @Schema(description = "单笔订单最多补贴邮费金额", example = "50.00")
    private Double maxSubsidy;

    @Schema(description = "优惠门槛类型，1=满件，2=订单金额达到门槛，3=无门槛", required = true, example = "3")
    @NotNull(message = "优惠门槛类型不能为空")
    private Integer thresholdType;

    @Schema(description = "购买数量大于等于", example = "5")
    private Integer minItems;

    @Schema(description = "当订单金额大于等于", example = "100.00")
    private Double minAmount;

    @Schema(description = "适用范围，1=全部商品，2=部分商品", required = true, example = "1")
    @NotNull(message = "适用范围不能为空")
    private Integer applicableRange;

    @Schema(description = "配送方式，1=Standard，2=Economy，3=Priority，4=Delivered by Seller", required = true, example = "1")
    @NotNull(message = "配送方式不能为空")
    private Integer deliveryMethod;

    @Schema(description = "区域，1=所有地区，2=部分区域", required = true, example = "1")
    @NotNull(message = "区域不能为空")
    private Integer area;
    @Schema(description = "状态")
    private Integer status;
}
