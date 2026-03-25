package com.srwasu.module.lazada.controller.admin.addtocart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - lazada加购优惠保存 Request VO")
@Data
public class AddToCartDiscountSaveReqVO {
    @Schema(description = "id", example = "1")
    private long id;
    @Schema(description = "sid", example = "1")
    private long sId;
    @Schema(description = "活动名称", example = "测试活动")
    private String name;

    @Schema(description = "活动开始时间")
    private LocalDateTime useBeginTime;

    @Schema(description = "活动结束时间")
    private LocalDateTime useEndTime;

    @Schema(description = "选择的主商品ID", example = "30248")
    private Long selectedProductId;

    @Schema(description = "单个主商品允许购买的最大加购商品数量", example = "5")
    private Integer maxAddOnQuantity;

    @Schema(description = "加购商品ID列表", example = "[30249]")
    private List<Long> addOnProductIds;
}
