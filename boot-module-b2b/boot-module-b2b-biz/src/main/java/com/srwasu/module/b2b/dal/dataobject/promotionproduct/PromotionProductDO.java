package com.srwasu.module.b2b.dal.dataobject.promotionproduct;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import com.srwasu.framework.mybatis.core.dataobject.BaseDO;

/**
 * b2b-外贸直通车-产品 DO
 *
 * @author BOOT源码
 */
@TableName("b2b_promotion_product")
@KeySequence("b2b_promotion_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromotionProductDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 外贸直通车id
     */
    private Long promotionId;
    /**
     * 产品id
     */
    private Long productId;

    private Long status;

    @TableField(exist = false)

    private String productName;

    @TableField(exist = false)

    private String groupName;

    @TableField(exist = false)

    private String productImg;

}