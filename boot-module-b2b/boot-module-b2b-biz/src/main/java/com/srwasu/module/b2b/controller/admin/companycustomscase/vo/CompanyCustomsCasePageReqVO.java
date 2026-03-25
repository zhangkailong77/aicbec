package com.srwasu.module.b2b.controller.admin.companycustomscase.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 公司外贸出口能力--用户案例分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CompanyCustomsCasePageReqVO extends PageParam {

    @Schema(description = "companyId", example = "11611")
    private Long comid;

    @Schema(description = "exportCapacityId", example = "16436")
    private Long exportCapacityId;

    @Schema(description = "客户名称", example = "芋艿")
    private String customerName;

    @Schema(description = "客户所在国家")
    private String country;

    @Schema(description = "产品名称", example = "张三")
    private String productName;

    @Schema(description = "年交易额")
    private String yearAmount;

    @Schema(description = "合作照片")
    private String cooperationImg;

    @Schema(description = "交易凭证")
    private String transactionReceipt;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}