package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.*;
import java.util.*;
import java.math.BigDecimal;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import com.alibaba.excel.annotation.*;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import static com.srwasu.framework.common.util.date.DateUtils.TIME_ZONE_DEFAULT;

@Schema(description = "管理后台 - 速卖通-商品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AliExpGoodsRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25159")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "商品标题")
    @ExcelProperty("商品标题")
    private String title;

    @Schema(description = "商品图片（多个图片）")
    @ExcelProperty("商品图片（多个图片）")
    private String img;
    @Schema(description = "列表展示图片")
    @ExcelProperty("列表展示图片")
    private String firstImg;

    @Schema(description = "计量单位")
    @ExcelProperty("计量单位")
    private Integer unit;

    @Schema(description = "销售方式", example = "1")
    @ExcelProperty("销售方式")
    private Integer saleType;

    @Schema(description = "库存减少方式", example = "1")
    @ExcelProperty("库存减少方式")
    private Integer inventoryReduceType;

    @Schema(description = "零售价", example = "13872")
    @ExcelProperty("零售价")
    private BigDecimal retailPrice;

    @Schema(description = "库存")
    @ExcelProperty("库存")
    private Long inventory;

    @Schema(description = "发货期")
    @ExcelProperty("发货期")
    private Integer deliveryDate;

    @Schema(description = "商品视频", example = "https://www.iocoder.cn")
    @ExcelProperty("商品视频")
    private String videoUrl;

    @Schema(description = "商品视频封面", example = "https://www.iocoder.cn")
    @ExcelProperty("商品视频封面")
    private String vodeoCoverUrl;

    @Schema(description = "商品描述", example = "你说的对")
    @ExcelProperty("商品描述")
    private String description;

    @Schema(description = "重量（kg）")
    @ExcelProperty("重量（kg）")
    private BigDecimal weight;

    @Schema(description = "长宽高")
    @ExcelProperty("长宽高")
    private String size;

    @Schema(description = "是否上架")
    @ExcelProperty("是否上架")
    private Integer putAway;

    @Schema(description = "是否橱窗推荐")
    @ExcelProperty("是否橱窗推荐")
    private Integer recommend;

    @Schema(description = "运费模板", example = "4480")
    @ExcelProperty("运费模板")
    private Long freightTemplateId;

    @Schema(description = "商品类别")
    @ExcelProperty("商品类别")
    private Long category;

    @Schema(description = "销售数量")
    @ExcelProperty("销售数量")
    private Long sellNum;

    @Schema(description = "创建者姓名", example = "李四")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND, timezone = TIME_ZONE_DEFAULT)
    private String createTime;

}