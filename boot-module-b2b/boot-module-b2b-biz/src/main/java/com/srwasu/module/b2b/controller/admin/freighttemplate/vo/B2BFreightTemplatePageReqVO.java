package com.srwasu.module.b2b.controller.admin.freighttemplate.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - b2b-运费模板分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class B2BFreightTemplatePageReqVO extends PageParam {

    @Schema(description = "运费模板名称", example = "张三")
    private String templeteName;

    @Schema(description = "选择发货地")
    private String shippingLocation;

    @Schema(description = "发货地邮编")
    private String shippingCode;

    @Schema(description = "解决方案 0:普货解决方案（一件代发专区适用） 1:带电解决方案（一件代发专区适用）2:美容个护解决方案	解决方案")
    private String solution;

    @Schema(description = "运费调整比例")
    private String rate;

    private Long creator;

}