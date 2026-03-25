package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-商品规格 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GoodsSpecsRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "26829")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "规格序号")
    @ExcelProperty("规格序号")
    private Integer specCode;

    @Schema(description = "规格名称", example = "王五")
    @ExcelProperty("规格名称")
    private String specName;

    @Schema(description = "规格详情（逗号分割）")
    @ExcelProperty("规格详情（逗号分割）")
    private String specValue;

    @Schema(description = "商品主键", example = "30384")
    @ExcelProperty("商品主键")
    private Long goodsId;

    @Schema(description = "创建者姓名", example = "王五")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}