package com.srwasu.module.tiktok.controller.admin.activitygift.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - tiktok促销活动创建赠送礼物关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ActivityGiftRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23516")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "购买数量达标即可获得礼物", example = "7326")
    @ExcelProperty("购买数量达标即可获得礼物")
    private Integer count;

    @Schema(description = "促销活动id", example = "1217")
    @ExcelProperty("促销活动id")
    private Long activityId;

    @Schema(description = "商品名称", example = "赵六")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "变体名称，比如32g 64g 128g")
    @ExcelProperty("变体名称，比如32g 64g 128g")
    private String 
variation;

    @Schema(description = "原价", example = "29708")
    @ExcelProperty("原价")
    private BigDecimal actualPrice;

    @Schema(description = "库存")
    @ExcelProperty("库存")
    private BigDecimal amount;

    @Schema(description = "每个订单索赔数量")
    @ExcelProperty("每个订单索赔数量")
    private Integer claimPerOrder;

    @Schema(description = "总索赔限额")
    @ExcelProperty("总索赔限额")
    private BigDecimal totalClaim;

    @Schema(description = "状态 0未使用 1可使用", example = "1")
    @ExcelProperty("状态 0未使用 1可使用")
    private Integer status;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "等级 1和2级")
    @ExcelProperty("等级 1和2级")
    private Integer level;

}