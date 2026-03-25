package com.srwasu.module.aliexpress.controller.admin.freighttemplate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-物流模板 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AliExpFreightTemplateRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27403")
    @ExcelProperty("主键id")
    private Integer id;

    @Schema(description = "物流名称（中文）", example = "李四")
    @ExcelProperty("物流名称（中文）")
    private String expressCnhName;

    @Schema(description = "物流名称（英文）", example = "李四")
    @ExcelProperty("物流名称（英文）")
    private String expressEngName;

    @Schema(description = "模板名称", example = "张三")
    @ExcelProperty("模板名称")
    private String name;

    @Schema(description = "到达时间类型", example = "2")
    @ExcelProperty("到达时间类型")
    private Integer arrivalTimeType;

    @Schema(description = "自定义送达时间")
    @ExcelProperty("自定义送达时间")
    private LocalDateTime arrivalTime;

    @Schema(description = "运达时间")
    @ExcelProperty("运达时间")
    private Integer arrivalDay;

    @Schema(description = "运费设置名称")
    @ExcelProperty("运费设置名称")
    private Integer freightTemplateCode;

    @Schema(description = "运费设置类型", example = "1")
    @ExcelProperty("运费设置类型")
    private Integer freightTemplateType;

    @Schema(description = "运费金额", example = "1048")
    @ExcelProperty("运费金额")
    private BigDecimal freightPrice;

    @Schema(description = "创建人姓名", example = "李四")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "是否设为默认 0否（默认）1是", example = "1")
    private Integer isDefault;

}