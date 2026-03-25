package com.srwasu.module.lazada.controller.admin.addtocart.vo;

import com.srwasu.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - lazada加购优惠分页 Request VO")
@Data
public class AddToCartDiscountPageReqVO extends PageParam {

    @Schema(description = "活动名称", example = "测试活动")
    private String name;

    @Schema(description = "活动开始时间")
    private LocalDateTime[] useBeginTime;

    @Schema(description = "活动结束时间")
    private LocalDateTime[] useEndTime;

    @Schema(description = "选择的主商品ID", example = "30248")
    private Long selectedProductId;

    @Schema(description = "是否删除，0 表示未删除，1 表示已删除", example = "0")
    private Boolean deleted;

    @Schema(description = "商店ID", example = "114")
    private Long sId;
}
