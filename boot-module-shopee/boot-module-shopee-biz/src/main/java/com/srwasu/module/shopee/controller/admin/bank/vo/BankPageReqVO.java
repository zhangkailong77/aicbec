package com.srwasu.module.shopee.controller.admin.bank.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - shopee-银行账户分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BankPageReqVO extends PageParam {

    @Schema(description = "s_id", example = "3622")
    private Long sId;

    @Schema(description = "账户名称", example = "10488")
    private String bankCount;

    @Schema(description = "银行名称", example = "张三")
    private String bankName;

    @Schema(description = "银行账号")
    private String bankNum;

    @Schema(description = "余额")
    private String money;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "是否默认")
    private Integer flag;

}