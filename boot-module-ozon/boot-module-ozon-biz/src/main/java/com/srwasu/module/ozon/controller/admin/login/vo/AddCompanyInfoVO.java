package com.srwasu.module.ozon.controller.admin.login.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: lambyang
 * @CreateTime: 2025-02-11
 * @Description:
 * @Version: 1.0
 */
@Schema(title = "公司信息")
@Data
public class AddCompanyInfoVO {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "公司名称")
    private String country;

    @Schema(description = "公司法定地址")
    private String address;

    @Schema(description = "统一社会信用码")
    private String creditId;

    @Schema(description = "公司纳税人识别号")
    private String payTaxesCode;

    @Schema(description = "社交工具电话")
    private String socialPhone;

    @Schema(description = "经营证书文件路径")
    private String certificateUrl;

    @Schema(description = "电子钱包")
    private String eWallet;
}
