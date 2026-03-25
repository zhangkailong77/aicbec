package com.srwasu.module.amazon.controller.admin.skus.vo;

import lombok.*;

import java.util.*;

import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;

import java.math.BigDecimal;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 商品规格分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SkusPageReqVO extends PageParam {

    @Schema(description = "库存id", example = "19939")
    private Integer goodsId;

    @Schema(description = "规格,使用,隔开")
    private String skuContent;

    @Schema(description = "规格值,使用,隔开")
    private String skuValue;

    @Schema(description = "库存容量")
    private Integer stock;

    @Schema(description = "价格", example = "8971")
    private BigDecimal price;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

}
