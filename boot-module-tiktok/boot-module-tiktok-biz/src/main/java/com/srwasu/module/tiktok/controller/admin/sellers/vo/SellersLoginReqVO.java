package com.srwasu.module.tiktok.controller.admin.sellers.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - tiktok卖家信息登录VO")
@Data
@ExcelIgnoreUnannotated
public class SellersLoginReqVO {


    @Schema(description = "电子邮箱")
    @ExcelProperty("电子邮箱")
    private String email;

    @Schema(description = "密码")
    @ExcelProperty("密码")
    private String pwd;

    @Schema(description = "电话号码")
    @ExcelProperty("电话号码")
    private String phone;

}