package com.srwasu.module.aliexpress.controller.admin.account.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 速卖通-银行账户新增/修改 Request VO")
@Data
public class AccountSaveReqVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19515")
    private Long id;

    @Schema(description = "sc")
    private String swiftCode;

    @Schema(description = "账户名称", example = "张三")
    private String accountName;

    @Schema(description = "银行账户", example = "13546")
    private String bankAccount;

    @Schema(description = "账户类型 1 人民币 2 美元", example = "2")
    private Integer accountType;

    @Schema(description = "总额")
    private BigDecimal totalAmount;

    @Schema(description = "冻结额度")
    private BigDecimal freezeAmount;

    @Schema(description = "可用额度")
    private BigDecimal usableAmount;

    @Schema(description = "创建人姓名", example = "芋艿")
    private String createName;

}