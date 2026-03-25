package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-商品规格分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GoodsSpecsPageReqVO extends PageParam {

    @Schema(description = "规格序号")
    private Integer specCode;

    @Schema(description = "规格名称", example = "王五")
    private String specName;

    @Schema(description = "规格详情（逗号分割）")
    private String specValue;

    @Schema(description = "商品主键", example = "30384")
    private Long goodsId;

    @Schema(description = "创建者姓名", example = "王五")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}