package com.srwasu.module.aliexpress.controller.admin.cart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-我的购物车 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CartRespVO {

    @Schema(description = "id主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28945")
    @ExcelProperty("id主键")
    private Long id;

    @Schema(description = "商品主键", example = "26915")
    @ExcelProperty("商品主键")
    private Long goodsId;

    @Schema(description = "商品销售价", example = "4623")
    @ExcelProperty("商品销售价")
    private BigDecimal retailPrice;

    @Schema(description = "商品运费", example = "16087")
    @ExcelProperty("商品运费")
    private BigDecimal freightPrice;

    @Schema(description = "创建者姓名", example = "赵六")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}