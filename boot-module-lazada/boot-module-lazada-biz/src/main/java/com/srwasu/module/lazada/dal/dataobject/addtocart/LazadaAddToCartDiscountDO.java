package com.srwasu.module.lazada.dal.dataobject.addtocart;

import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("lazada_addtocart_discount")
public class LazadaAddToCartDiscountDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 活动名称
     */
    private String name;

    /**
     * 活动开始时间
     */
    private LocalDateTime useBeginTime;

    /**
     * 活动结束时间
     */
    private LocalDateTime useEndTime;

    /**
     * 选择的主商品ID
     */
    private Long selectedProductId;

    /**
     * 单个主商品允许购买的最大加购商品数量
     */
    private Integer maxAddOnQuantity;

    /**
     * 加购商品ID列表 (JSON格式)
     */
    private String addOnProductIds;
    /**
     * 商店ID
     */
    private Long sId;
}
