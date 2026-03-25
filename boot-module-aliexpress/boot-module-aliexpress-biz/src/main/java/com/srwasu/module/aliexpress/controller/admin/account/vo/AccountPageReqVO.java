package com.srwasu.module.aliexpress.controller.admin.account.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-银行账户分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AccountPageReqVO extends PageParam {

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
    private Long creator;
    private Date startTime;
    private Long teamId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}