package com.srwasu.module.aliexpress.controller.admin.activity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-店铺活动 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ActivityGoodsRefRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "6936")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "商品id", example = "28412")
    @ExcelProperty("商品id")
    private Long goodsId;
    @Schema(description = "商品名称", example = "28412")
    @ExcelProperty("商品名称")
    private String goodsName;
    @Schema(description = "商品列表展示图片", example = "url")
    @ExcelProperty("商品列表展示图片")
    private String goodsFirImg;

    @Schema(description = "活动id", example = "9005")
    @ExcelProperty("活动id")
    private Long activityId;

    @Schema(description = "创建者姓名", example = "赵六")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    /**
     * 商品数量
     */
    @Schema(description = "商品数量", example = "1")
    private Integer num;
    /**
     * 折扣率
     */
    @Schema(description = "商品折扣率", example = "99")
    private BigDecimal discount;

    @Schema(description = "商品价格", example = "30103")
    private String retailPrice;

}