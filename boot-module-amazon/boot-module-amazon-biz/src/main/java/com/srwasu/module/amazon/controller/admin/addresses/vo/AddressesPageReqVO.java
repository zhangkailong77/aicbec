package com.srwasu.module.amazon.controller.admin.addresses.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "亚马逊管理后台 - 地址分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AddressesPageReqVO extends PageParam {

    @Schema(description = "卖家id，关联作用", example = "7853")
    private Integer sellerId;

    @Schema(description = "地址")
    private String address;

    @Schema(description = "详细地址")
    private String address2;

    @Schema(description = "市/城区")
    private String city;

    @Schema(description = "省")
    private String province;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "邮编")
    private String postcode;

    @Schema(description = "电话")
    private String telephone;

    @Schema(description = "地址类型，0公司地址，1亚马逊账单地址，2正式注册公司地址，3退货地址，4发货地址 ，5办公地址", example = "2")
    private Integer type;

    @Schema(description = "是否使用，0未使用，1默认地址")
    private Integer enable;

    @Schema(description = "退货发送时间，周几，7即是周天")
    private Integer[] deliveryDate;

    @Schema(description = "说明，0无说明，1我授权承运人在次地址无人时离开包裹")
    private Integer instructions;

    @Schema(description = "地址全名", example = "芋艿")
    private String fullName;

    @Schema(description = "生成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date[] createTime;

}
