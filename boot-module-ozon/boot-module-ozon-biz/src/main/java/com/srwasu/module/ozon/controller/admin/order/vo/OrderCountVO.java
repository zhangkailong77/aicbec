package com.srwasu.module.ozon.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * srwasu-cbec-null.java
 *
 * @author 这货不是酷盖
 * @date 2025/02/09
 **/
@Schema(description = "Ozon管理后台 - Ozon配送方式的订单数量")
@Data
public class OrderCountVO {
    private Long deliveryMethodId;
    private Integer orderCount;
}
