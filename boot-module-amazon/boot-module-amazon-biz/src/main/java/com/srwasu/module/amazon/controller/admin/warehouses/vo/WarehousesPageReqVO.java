package com.srwasu.module.amazon.controller.admin.warehouses.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 亚马逊仓库分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarehousesPageReqVO extends PageParam {

    @Schema(description = "仓库名称", example = "芋艿")
    private String name;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "省")
    private String province;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "全名地址")
    private String fullAddress;

    @Schema(description = "生成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

}
