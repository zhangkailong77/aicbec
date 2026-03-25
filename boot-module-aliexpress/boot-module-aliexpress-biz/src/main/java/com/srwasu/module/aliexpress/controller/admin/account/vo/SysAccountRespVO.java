package com.srwasu.module.aliexpress.controller.admin.account.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-系统账户 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SysAccountRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "7157")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "账户类型1 人民币 2美元", example = "2")
    @ExcelProperty("账户类型1 人民币 2美元")
    private Integer accountType;

    @Schema(description = "账户总额")
    @ExcelProperty("账户总额")
    private BigDecimal totalAmount;

    @Schema(description = "冻结金额")
    @ExcelProperty("冻结金额")
    private BigDecimal freezeAmount;

    @Schema(description = "可用金额")
    @ExcelProperty("可用金额")
    private BigDecimal usableAmount;

    @Schema(description = "创建者姓名", example = "张三")
    @ExcelProperty("创建者姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}