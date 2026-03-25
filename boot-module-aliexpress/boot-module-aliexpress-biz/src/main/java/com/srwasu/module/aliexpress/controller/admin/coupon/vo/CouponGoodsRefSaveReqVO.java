package com.srwasu.module.aliexpress.controller.admin.coupon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.util.*;

@Schema(description = "管理后台 - 速卖通-优惠券-商品关联新增/修改 Request VO")
@Data
public class CouponGoodsRefSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "25276")
    private Long id;

    @Schema(description = "商品主键", example = "30103")
    private Long goodsId;

    @Schema(description = "优惠券id", example = "14851")
    private Long couponId;

    @Schema(description = "创建姓名", example = "芋艿")
    private String createName;

}