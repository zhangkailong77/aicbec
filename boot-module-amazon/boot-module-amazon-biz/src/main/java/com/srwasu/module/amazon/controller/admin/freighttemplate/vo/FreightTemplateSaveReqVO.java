package com.srwasu.module.amazon.controller.admin.freighttemplate.vo;

import com.srwasu.module.amazon.controller.admin.freighttemplatecarrier.vo.FreightTemplateCarrierSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "亚马逊管理后台 - 运费模板新增/修改 Request VO")
@Data
public class FreightTemplateSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "29427")
    private Integer id;

    @Schema(description = "标题名")
    private String title;

    @Schema(description = "发货地")
    private String placeOfDelivery;

    @Schema(description = "邮编")
    private String placeOfDeliveryCode;
    @Schema(description = "卖家id", example = "2367")
    private Integer sellerId;
    @Schema(description = "支持物流方式，1快递，2空运快箱，3海运快箱")
    private Integer supportLogisticsMode;

    @Schema(description = "解决方案,1普货解决方案，2带电解决方案，3美容个护解决方案，4眼镜解决方案，5自定义方案	")
    private Integer solution;
    @Schema(description = "是否带电,1普货，2带电")
    private Integer light;

    @Schema(description = "优选跨境直采")
    private String optimizationDirectMining;

    @Schema(description = "优选行业专线")
    private String optimizationDedicatedLine;

    @Schema(description = "标准跨境直采")
    private String standardDirectMining;
    @Schema(description = "运费调整比例")
    private Integer rate;
    @Schema(description = "标准行业专线")
    private String standardDedicatedLine;

    @Schema(description = "经济跨境直采")
    private String economicsDirectMining;

    @Schema(description = "经济行业专线")
    private String economicsDedicatedLine;

    @Schema(description = "小包跨境直采")
    private String smallBagDirectMining;

    @Schema(description = "小包行业专线")
    private String smallBagDedicatedLine;

    @Schema(description = "承运商列表")
    private List<FreightTemplateCarrierSaveReqVO> freightTemplateCarrierList;

}
