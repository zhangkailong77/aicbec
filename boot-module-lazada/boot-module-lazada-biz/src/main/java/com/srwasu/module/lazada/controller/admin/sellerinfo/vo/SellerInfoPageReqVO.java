package com.srwasu.module.lazada.controller.admin.sellerinfo.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.srwasu.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - lazada注册信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SellerInfoPageReqVO extends PageParam {

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "用户uid", example = "27233")
    private Long uid;

    @Schema(description = "卖家类型0:个人 1：企业", example = "2")
    private Integer sellerType;

    @Schema(description = "全名", example = "芋艿")
    private String fullName;

    @Schema(description = "身份证号/护照号")
    private String cardNumber;

    @Schema(description = "公司名称", example = "张三")
    private String companyName;

    @Schema(description = "企业注册号")
    private String registration;

    @Schema(description = "店铺名称", example = "芋艿")
    private String shopName;

    @Schema(description = "收货地址")
    private String pickupAddress;

    @Schema(description = "电子邮箱")
    private String email;

    @Schema(description = "运输渠道")
    private String shippingChannel;

    @Schema(description = "手机号")
    private String phoneNumber;

    @Schema(description = "竞赛id练习模式没有id", example = "11902")
    private Integer scheduleId;

}