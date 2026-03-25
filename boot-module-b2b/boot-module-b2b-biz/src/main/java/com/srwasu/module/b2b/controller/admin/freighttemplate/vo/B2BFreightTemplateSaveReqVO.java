package com.srwasu.module.b2b.controller.admin.freighttemplate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - b2b-运费模板新增/修改 Request VO")
@Data
public class B2BFreightTemplateSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9952")
    private Long id;

    @Schema(description = "运费模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "运费模板名称不能为空")
    private String templeteName;

    @Schema(description = "选择发货地", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "选择发货地不能为空")
    private String shippingLocation;

    @Schema(description = "发货地邮编", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "发货地邮编不能为空")
    private String shippingCode;

    @Schema(description = "解决方案 0:普货解决方案（一件代发专区适用） 1:带电解决方案（一件代发专区适用）2:美容个护解决方案	解决方案", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "解决方案 0:普货解决方案（一件代发专区适用） 1:带电解决方案（一件代发专区适用）2:美容个护解决方案	解决方案不能为空")
    private String solution;

    @Schema(description = "运费调整比例", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "运费调整比例不能为空")
    private String rate;

    private Long creator;

}