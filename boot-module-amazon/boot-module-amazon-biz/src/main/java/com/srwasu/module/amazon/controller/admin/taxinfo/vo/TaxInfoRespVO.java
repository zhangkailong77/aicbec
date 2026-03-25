package com.srwasu.module.amazon.controller.admin.taxinfo.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "亚马逊管理后台 - 税务信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TaxInfoRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "19195")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "是否拥有RFC，1拥有")
    @ExcelProperty("是否拥有RFC，1拥有")
    private Integer isRfc;

    @Schema(description = "RFC编号")
    @ExcelProperty("RFC编号")
    private String rfcCode;

    @Schema(description = "用于目的", example = "李四")
    @ExcelProperty("用于目的")
    private String legalName;

    @Schema(description = "国家")
    @ExcelProperty("国家")
    private String country;

    @Schema(description = "省")
    @ExcelProperty("省")
    private String province;
    @Schema(description = "卖家id")
    private Integer sellerId;
    @Schema(description = "城市")
    @ExcelProperty("城市")
    private String city;

    @Schema(description = "地址")
    @ExcelProperty("地址")
    private String address;

    @Schema(description = "地址2")
    @ExcelProperty("地址2")
    private String address2;

    @Schema(description = "邮编")
    @ExcelProperty("邮编")
    private String postcode;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;

}
