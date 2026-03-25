package com.srwasu.module.aliexpress.controller.admin.account.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author huanx
 * @date 2024/1/17 9:46
 */
@Schema(description = "管理后台 - 速卖通-个人账户总览VO")
@Data
public class AccountOverviewRespVO {

    public AccountOverviewRespVO(){

    }

    public AccountOverviewRespVO(Integer type) {
        this.type = type;
    }

    @Schema(description = "总额")
    private BigDecimal total = BigDecimal.ZERO;

    @Schema(description = "冻结额度")
    private BigDecimal freeze = BigDecimal.ZERO;

    @Schema(description = "可用额度")
    private BigDecimal usable = BigDecimal.ZERO;

    @Schema(description = "账户类型")
    private Integer type;
    @Schema(description = "提现账户个数")
    private Integer count = 0;
}
