package com.srwasu.module.aliexpress.controller.admin.buyerinfo.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 速卖通-买家信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BuyerInfoPageReqVO extends PageParam {

    @Schema(description = "英文名", example = "芋艿")
    private String engName;

    @Schema(description = "中文名", example = "芋艿")
    private String cnhName;

    @Schema(description = "所在国家")
    private String country;

    @Schema(description = "所在城市")
    private String city;

    @Schema(description = "收获地址")
    private String address;

    @Schema(description = "联系电话")
    private String telephone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "创建者名称", example = "芋艿")
    private String createName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}