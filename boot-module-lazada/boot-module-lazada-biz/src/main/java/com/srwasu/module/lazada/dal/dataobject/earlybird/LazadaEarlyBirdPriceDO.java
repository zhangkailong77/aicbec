package com.srwasu.module.lazada.dal.dataobject.earlybird;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("lazada_early_bird_price")
public class LazadaEarlyBirdPriceDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 店铺ID
     */
    private Long sId;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 折扣价
     */
    private BigDecimal discountPrice;

    /**
     * 促销商品数量
     */
    private Integer promoProduct;

}
