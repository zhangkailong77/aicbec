package com.srwasu.module.lazada.controller.admin.addtocart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - lazada加购优惠 Response VO")
@Data
public class AddToCartDiscountRespVO {

    @Schema(description = "活动ID", example = "1")
    private Long id;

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

    @Schema(description = "创建者", example = "admin")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者", example = "admin")
    private String updater;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "是否删除，0 表示未删除，1 表示已删除", example = "0")
    private Boolean deleted;

    @Schema(description = "商店ID", example = "114")
    private Long sId;
}
