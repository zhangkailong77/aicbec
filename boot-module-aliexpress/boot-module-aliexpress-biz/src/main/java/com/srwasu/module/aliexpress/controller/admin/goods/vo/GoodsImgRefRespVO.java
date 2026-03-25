package com.srwasu.module.aliexpress.controller.admin.goods.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-商品图片关联 Response VO")
@Data
@ExcelIgnoreUnannotated
public class GoodsImgRefRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23238")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "商品id", example = "24374")
    @ExcelProperty("商品id")
    private Long goodsId;

    @Schema(description = "文件id", example = "30880")
    @ExcelProperty("文件id")
    private Long fileId;

    @Schema(description = "是否代表图（0否 1是）")
    @ExcelProperty("是否代表图（0否 1是）")
    private Boolean isMain;

    @Schema(description = "创建人姓名", example = "赵六")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}