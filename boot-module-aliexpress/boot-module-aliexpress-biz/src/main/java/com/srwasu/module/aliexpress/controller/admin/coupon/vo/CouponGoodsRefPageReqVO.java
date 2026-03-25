package com.srwasu.module.aliexpress.controller.admin.coupon.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-优惠券-商品关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CouponGoodsRefPageReqVO extends PageParam {

    @Schema(description = "商品主键", example = "30103")
    private Long goodsId;

    @Schema(description = "优惠券id", example = "14851")
    private Long couponId;

    @Schema(description = "创建姓名", example = "芋艿")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}