package com.srwasu.module.amazon.controller.admin.taxinfo.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 税务信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TaxInfoPageReqVO extends PageParam {

    @Schema(description = "是否拥有RFC，1拥有")
    private Integer isRfc;

    @Schema(description = "RFC编号")
    private String rfcCode;

    @Schema(description = "用于目的", example = "李四")
    private String legalName;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "省")
    private String province;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "地址2")
    private String address2;

    @Schema(description = "邮编")
    private String postcode;
    @Schema(description = "卖家id")
    private Integer sellerId;


    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

}
