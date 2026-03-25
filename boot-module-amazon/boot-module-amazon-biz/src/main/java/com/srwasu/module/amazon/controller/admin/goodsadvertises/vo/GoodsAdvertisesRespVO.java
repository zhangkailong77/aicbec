package com.srwasu.module.amazon.controller.admin.goodsadvertises.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Schema(description = "亚马逊管理后台 - 广告_商品关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GoodsAdvertisesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3046")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "商品名称")
    @ExcelProperty("商品名称")
    private String goodsTitle;

    @Schema(description = "商品价格", example = "11494")
    @ExcelProperty("商品价格")
    private BigDecimal goodsPrice;

    @Schema(description = "商品图片地址")
    @ExcelProperty("商品图片地址")
    private String goodsImg;

    @Schema(description = "库存")
    @ExcelProperty("库存")
    private Integer goodsStock;

    @Schema(description = "广告id", example = "27184")
    @ExcelProperty("广告id")
    private Integer refAdvertiseId;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
