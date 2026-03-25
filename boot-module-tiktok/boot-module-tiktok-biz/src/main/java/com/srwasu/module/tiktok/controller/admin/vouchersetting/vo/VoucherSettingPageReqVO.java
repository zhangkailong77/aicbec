package com.srwasu.module.tiktok.controller.admin.vouchersetting.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - tiktok优惠券设置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class VoucherSettingPageReqVO extends PageParam {

    @Schema(description = "促销活动id", example = "4926")
    private Integer activityId;

    @Schema(description = "0是优惠金额，1是折扣百分比", example = "1")
    private Integer type;

    @Schema(description = "优惠金额")
    private BigDecimal money;

    @Schema(description = "最低消费类型 0具体消费 1无限制", example = "1")
    private Integer miniSpendType;

    @Schema(description = "最低消费值")
    private BigDecimal minSpend;
    @Schema(description = "卖家id", example = "1")
    private Integer sellerId;
    @Schema(description = "使用数量")
    private Integer usageQuantity;

    @Schema(description = "索赔数量")
    private Integer claims;

    @Schema(description = "最大折扣值类型 0具体值 1无限制", example = "2")
    private Integer maxDiscountType;

    @Schema(description = "最大折扣值", example = "21311")
    private BigDecimal maxDiscount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}