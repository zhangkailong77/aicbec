package com.srwasu.module.aliexpress.controller.admin.account.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 速卖通-银行账户 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AccountRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19515")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "sc")
    @ExcelProperty("sc")
    private String swiftCode;

    @Schema(description = "账户名称", example = "张三")
    @ExcelProperty("账户名称")
    private String accountName;

    @Schema(description = "银行账户", example = "13546")
    @ExcelProperty("银行账户")
    private String bankAccount;

    @Schema(description = "账户类型 1 人民币 2 美元", example = "2")
    @ExcelProperty("账户类型 人民币 美元")
    private Integer accountType;

    @Schema(description = "总额")
    @ExcelProperty("总额")
    private BigDecimal totalAmount;

    @Schema(description = "冻结额度")
    @ExcelProperty("冻结额度")
    private BigDecimal freezeAmount;

    @Schema(description = "可用额度")
    @ExcelProperty("可用额度")
    private BigDecimal usableAmount;

    @Schema(description = "创建人姓名", example = "芋艿")
    @ExcelProperty("创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}