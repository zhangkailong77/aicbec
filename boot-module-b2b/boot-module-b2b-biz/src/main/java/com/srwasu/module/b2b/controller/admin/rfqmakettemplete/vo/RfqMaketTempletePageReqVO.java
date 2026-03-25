package com.srwasu.module.b2b.controller.admin.rfqmakettemplete.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.srwasu.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - b2b-rfq市场模板分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RfqMaketTempletePageReqVO extends PageParam {

    @Schema(description = "产品及价格ids", example = "26117")
    private String productPriceInfoId;

    @Schema(description = "报价补充信息-是否提供样品 0;否1;是")
    private Integer provideFlag;

    @Schema(description = "报价补充信息-给买家的消息")
    private String message;

    @Schema(description = "报价补充信息-提供免费样品")
    private Integer provideFreeFlag;

    @Schema(description = "报价补充信息-样品运费支付方 0：买家 1：卖家 2协商")
    private Integer freightPayer;

    @Schema(description = "提供样品-天数")
    private Integer days;

    @Schema(description = "报价置顶服务 0:否 1:是")
    private Integer addedServicesFlag;

    @Schema(description = "创建人id")
    private Long createUser;

}