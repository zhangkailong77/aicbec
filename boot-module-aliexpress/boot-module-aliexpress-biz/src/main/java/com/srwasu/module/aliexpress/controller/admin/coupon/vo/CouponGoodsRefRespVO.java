package com.srwasu.module.aliexpress.controller.admin.coupon.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-优惠券-商品关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CouponGoodsRefRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "25276")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "商品主键", example = "30103")
    @ExcelProperty("商品主键")
    private Long goodsId;

    @Schema(description = "商品名称", example = "30103")
    @ExcelProperty("商品名称")
    private String goodsName;
    @Schema(description = "商品列表展示图片", example = "url")
    @ExcelProperty("商品列表展示图片")
    private String goodsFirImg;

    @Schema(description = "商品价格", example = "30103")
    @ExcelProperty("商品价格")
    private String retailPrice;

    @Schema(description = "优惠券id", example = "14851")
    @ExcelProperty("优惠券id")
    private Long couponId;

    @Schema(description = "创建姓名", example = "芋艿")
    @ExcelProperty("创建姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}