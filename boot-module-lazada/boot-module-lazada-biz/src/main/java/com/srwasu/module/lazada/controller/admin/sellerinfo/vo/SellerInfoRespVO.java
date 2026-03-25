package com.srwasu.module.lazada.controller.admin.sellerinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - lazada注册信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SellerInfoRespVO {

    @Schema(description = "主键id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21294")
    @ExcelProperty("主键id")
    private Long id;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "用户uid", requiredMode = Schema.RequiredMode.REQUIRED, example = "27233")
    @ExcelProperty("用户uid")
    private Long uid;

    @Schema(description = "卖家类型0:个人 1：企业", example = "2")
    @ExcelProperty("卖家类型0:个人 1：企业")
    private Integer sellerType;

    @Schema(description = "全名", example = "芋艿")
    @ExcelProperty("全名")
    private String fullName;

    @Schema(description = "身份证号/护照号")
    @ExcelProperty("身份证号/护照号")
    private String cardNumber;

    @Schema(description = "公司名称", example = "张三")
    @ExcelProperty("公司名称")
    private String companyName;

    @Schema(description = "企业注册号")
    @ExcelProperty("企业注册号")
    private String registration;

    @Schema(description = "店铺名称", example = "芋艿")
    @ExcelProperty("店铺名称")
    private String shopName;

    @Schema(description = "收货地址")
    @ExcelProperty("收货地址")
    private String pickupAddress;

    @Schema(description = "电子邮箱")
    @ExcelProperty("电子邮箱")
    private String email;

    @Schema(description = "运输渠道")
    @ExcelProperty("运输渠道")
    private String shippingChannel;

    @Schema(description = "手机号")
    @ExcelProperty("手机号")
    private String phoneNumber;

    @Schema(description = "竞赛id练习模式没有id", example = "11902")
    @ExcelProperty("竞赛id练习模式没有id")
    private Integer scheduleId;

}