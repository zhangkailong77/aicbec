package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-商品基本属性 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GoodsBasicAttrRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20148")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "属性")
    @ExcelProperty("属性")
    private String attribute;

    @Schema(description = "属性值")
    @ExcelProperty("属性值")
    private String attributeValue;

    @Schema(description = "商品主键", example = "30212")
    @ExcelProperty("商品主键")
    private Long goodsId;

    @Schema(description = "创建者姓名", example = "张三")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}