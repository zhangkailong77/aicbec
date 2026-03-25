package com.srwasu.module.lazada.controller.admin.freeshipping.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Schema(description = "分页查询lazada包邮活动请求 VO")
public class FreeShippingPageReqVO extends PageParam {

    @Schema(description = "店铺ID", example = "114")
    private Long sId;

    @Schema(description = "活动名称", example = "测试活动")
    private String name;

    @Schema(description = "活动开始时间", example = "2024-07-17T08:49:59")
    private LocalDateTime[] useBeginTime;

    @Schema(description = "活动结束时间", example = "2025-07-17T08:49:59")
    private LocalDateTime[] useEndTime;

    @Schema(description = "活动预算类型，1=无预算上限，2=有限预算", example = "1")
    private Integer budgetType;

    @Schema(description = "补贴类型，1=全部包邮，2=部分包邮", example = "1")
    private Integer subsidyType;

    @Schema(description = "优惠门槛类型，1=满件，2=订单金额达到门槛，3=无门槛", example = "3")
    private Integer thresholdType;

    @Schema(description = "适用范围，1=全部商品，2=部分商品", example = "1")
    private Integer applicableRange;

    @Schema(description = "配送方式，1=Standard，2=Economy，3=Priority，4=Delivered by Seller", example = "1")
    private Integer deliveryMethod;

    @Schema(description = "区域，1=所有地区，2=部分区域", example = "1")
    private Integer area;
    @Schema(description = "状态")
    private Integer status;
}
