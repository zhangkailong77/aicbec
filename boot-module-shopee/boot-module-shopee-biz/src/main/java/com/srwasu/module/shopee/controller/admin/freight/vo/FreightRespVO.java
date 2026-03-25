package com.srwasu.module.shopee.controller.admin.freight.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - shopee-快递 Response VO")
@Data
@ExcelIgnoreUnannotated
public class FreightRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "31705")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "s_id", example = "22707")
    @ExcelProperty("s_id")
    private Long sId;

    @Schema(description = "运费促销名称", example = "张三")
    @ExcelProperty("运费促销名称")
    private String name;

    @Schema(description = "0没有限时1所选的促销期间")
    @ExcelProperty("0没有限时1所选的促销期间")
    private Integer during;

    @Schema(description = "这块预算")
    @ExcelProperty("这块预算")
    private Integer discountBudget;

    @Schema(description = "渠道")
    @ExcelProperty("渠道")
    private String chanel;

    @Schema(description = "运费json数组")
    @ExcelProperty("运费json数组")
    private String value;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "折扣预算开始时间")
    private String beginTime;

    @Schema(description = "折扣预算结束时间")
    private String endTime;

    @Schema(description = "折扣预算value")
    private String discountValue;

    private String status;


}