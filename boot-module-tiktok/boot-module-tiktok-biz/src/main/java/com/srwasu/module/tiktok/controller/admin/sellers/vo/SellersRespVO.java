package com.srwasu.module.tiktok.controller.admin.sellers.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - tiktok卖家信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SellersRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30147")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "电子邮箱")
    @ExcelProperty("电子邮箱")
    private String email;

    @Schema(description = "密码")
    @ExcelProperty("密码")
    private String pwd;

    @Schema(description = "电话号码")
    @ExcelProperty("电话号码")
    private String phone;

    @Schema(description = "账户", example = "11640")
    @ExcelProperty("账户")
    private String account;

    @Schema(description = "店铺名称", example = "李四")
    @ExcelProperty("店铺名称")
    private String shopName;

    @Schema(description = "店铺图片")
    @ExcelProperty("店铺图片")
    private String icon;

    @Schema(description = "店铺代码")
    @ExcelProperty("店铺代码")
    private String shopCode;

    @Schema(description = "公司注册号码")
    @ExcelProperty("公司注册号码")
    private String number;

    @Schema(description = "业务类型", example = "2")
    @ExcelProperty("业务类型")
    private Integer type;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "公司名称", example = "李四")
    @ExcelProperty("公司名称")
    private String companyName;
    @Schema(description = "卖家类型，0个人 1企业", example = "1")
    private Integer sellerType;
    @Schema(description = "营业执照url", example = "")
    private String licenseUrl;
    @Schema(description = "身份证照片url", example = "")
    private String cardUrl;
    private Long uid;
    /**
     * 身份证号码
     */
    @Schema(description = "身份证号码", example = "")
    private String cardNumber;
    /**
     * 企业主姓名
     */
    @Schema(description = "企业主姓名", example = "")
    private String businessOwnerName;
    /**
     * 出生日期
     */
    @Schema(description = "出生日期", example = "")
    private LocalDateTime birth;
    /**
     * 居住地址
     */
    @Schema(description = "居住地址", example = "")
    private String address;
    /**
     * 附加联系方式
     */
    @Schema(description = "附加联系方式", example = "")
    private String additionalPhone;
    @Schema(description = "附加邮箱地址", example = "")
    private String additionalEmail;
    @Schema(description = "店铺邮箱", example = "")
    private String shopEmail;
    @Schema(description = "店铺手机号", example = "")
    private String shopPhone;
}