package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-商品规格-最小存货单位分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GoodsSpecsSkuPageReqVO extends PageParam {

    @Schema(description = "规格详情")
    private String content;

    @Schema(description = "库存")
    private Integer stock;

    @Schema(description = "原价", example = "25752")
    private BigDecimal originalPrice;

    @Schema(description = "现价", example = "18823")
    private BigDecimal currentPrice;

    @Schema(description = "商品规格主键", example = "20906")
    private Long specsId;

    @Schema(description = "商品主键", example = "21441")
    private Long goodsId;

    @Schema(description = "创建者姓名", example = "王五")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}