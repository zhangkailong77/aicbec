package com.srwasu.module.amazon.controller.admin.goodscoupons.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 优惠券_商品关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GoodsCouponsPageReqVO extends PageParam {

    @Schema(description = "商品名称")
    private String goodsTitle;

    @Schema(description = "商品价格", example = "11160")
    private BigDecimal goodsPrice;

    @Schema(description = "商品图片地址")
    private String goodsImg;

    @Schema(description = "库存")
    private Integer goodsStock;

    @Schema(description = "优惠券id", example = "21515")
    private Integer refCouponId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

}
