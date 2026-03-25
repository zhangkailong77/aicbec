package com.srwasu.module.aliexpress.controller.admin.cart.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-我的购物车分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CartPageReqVO extends PageParam {

    @Schema(description = "商品主键", example = "26915")
    private Long goodsId;

    @Schema(description = "商品销售价", example = "4623")
    private BigDecimal retailPrice;

    @Schema(description = "商品运费", example = "16087")
    private BigDecimal freightPrice;

    @Schema(description = "创建者姓名", example = "赵六")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}