package com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-买家信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class BuyerInfoRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "12756")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "英文名", example = "芋艿")
    @ExcelProperty("英文名")
    private String engName;

    @Schema(description = "中文名", example = "芋艿")
    @ExcelProperty("中文名")
    private String cnhName;

    @Schema(description = "所在国家")
    @ExcelProperty("所在国家")
    private String country;

    @Schema(description = "所在城市")
    @ExcelProperty("所在城市")
    private String city;

    @Schema(description = "收获地址")
    @ExcelProperty("收获地址")
    private String address;

    @Schema(description = "联系电话")
    @ExcelProperty("联系电话")
    private String telephone;

    @Schema(description = "邮箱")
    @ExcelProperty("邮箱")
    private String email;

    @Schema(description = "创建者名称", example = "芋艿")
    @ExcelProperty("创建者名称")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}