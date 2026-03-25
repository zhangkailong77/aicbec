package com.srwasu.module.amazon.controller.admin.addresses.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "亚马逊管理后台 - 地址 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AddressesRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "141")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "卖家id，关联作用", example = "7853")
    @ExcelProperty("卖家id，关联作用")
    private Integer sellerId;

    @Schema(description = "地址")
    @ExcelProperty("地址")
    private String address;

    @Schema(description = "详细地址")
    @ExcelProperty("详细地址")
    private String address2;

    @Schema(description = "市/城区")
    @ExcelProperty("市/城区")
    private String city;

    @Schema(description = "省")
    @ExcelProperty("省")
    private String province;

    @Schema(description = "国家")
    @ExcelProperty("国家")
    private String country;

    @Schema(description = "邮编")
    @ExcelProperty("邮编")
    private String postcode;

    @Schema(description = "电话")
    @ExcelProperty("电话")
    private String telephone;

    @Schema(description = "地址类型，0公司地址，1亚马逊账单地址，2正式注册公司地址，3退货地址，4发货地址 ，5办公地址", example = "2")
    @ExcelProperty("地址类型，0公司地址，1亚马逊账单地址，2正式注册公司地址，3退货地址，4发货地址 ，5办公地址")
    private Integer type;

    @Schema(description = "是否使用，0未使用，1默认地址")
    @ExcelProperty("是否使用，0未使用，1默认地址")
    private Integer enable;

    @Schema(description = "退货发送时间，周几，7即是周天")
    @ExcelProperty("退货发送时间，周几，7即是周天")
    private Integer deliveryDate;

    @Schema(description = "说明，0无说明，1我授权陈云人在次地址无人时离开包裹")
    @ExcelProperty("说明，0无说明，1我授权陈云人在次地址无人时离开包裹")
    private Integer instructions;

    @Schema(description = "地址全名", example = "芋艿")
    @ExcelProperty("地址全名")
    private String fullName;

    @Schema(description = "生成时间")
    @ExcelProperty("生成时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
